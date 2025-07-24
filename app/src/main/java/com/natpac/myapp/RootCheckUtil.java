package com.natpac.myapp;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.util.Log;

import com.scottyab.rootbeer.RootBeer;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.List;
public class RootCheckUtil {

        public static boolean isDeviceRooted(Context context) {
            return isRootedWithRootBeer(context)
                    || hasSuBinary()
                    || checkDangerousProps()
                    || detectMagiskFiles()
                    || detectSuspiciousProcesses(context)
                    || isFridaDetected()
                    || isTracerPidDetected()
                    || isEmulator();
        }

        private static boolean isRootedWithRootBeer(Context context) {
            return new RootBeer(context).isRooted();
        }

        private static boolean hasSuBinary() {
            String[] suPaths = {
                    "/sbin/su", "/system/bin/su", "/system/xbin/su",
                    "/data/local/xbin/su", "/data/local/bin/su",
                    "/system/sd/xbin/su", "/system/bin/.ext/.su",
                    "/system/usr/we-need-root/su.backup", "/system/xbin/mu"
            };

            for (String path : suPaths) {
                if (new File(path).exists()) {
                    Log.w("RootCheckUtil", "SU binary found: " + path);
                    return true;
                }
            }
            return false;
        }

        private static boolean checkDangerousProps() {
            String[][] props = {
                    {"ro.debuggable", "1"},
                    {"ro.secure", "0"},
                    {"ro.build.tags", "test-keys"}
            };

            for (String[] prop : props) {
                String value = getSystemProperty(prop[0]);
                if (value != null && value.equals(prop[1])) {
                    Log.w("RootCheckUtil", "Suspicious property: " + prop[0] + "=" + value);
                    return true;
                }
            }
            return false;
        }

        private static String getSystemProperty(String propName) {
            try {
                Process process = Runtime.getRuntime().exec("getprop " + propName);
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                return reader.readLine();
            } catch (Exception e) {
                return null;
            }
        }

        private static boolean detectMagiskFiles() {
            String[] paths = {
                    "/sbin/.magisk", "/data/adb/modules",
                    "/system/bin/magisk", "/system/xbin/magisk",
                    "/system/bin/zygisk"
            };

            for (String path : paths) {
                if (new File(path).exists()) {
                    Log.w("RootCheckUtil", "Magisk/Zygisk file found: " + path);
                    return true;
                }
            }
            return false;
        }

        private static boolean detectSuspiciousProcesses(Context context) {
            String[] keywords = {"frida", "xposed", "magisk", "lsposed"};

            ActivityManager am = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
            if (am == null) return false;

            List<ActivityManager.RunningAppProcessInfo> processes = am.getRunningAppProcesses();
            if (processes == null) return false;

            for (ActivityManager.RunningAppProcessInfo proc : processes) {
                for (String keyword : keywords) {
                    if (proc.processName.toLowerCase().contains(keyword)) {
                        Log.w("RootCheckUtil", "Suspicious process: " + proc.processName);
                        return true;
                    }
                }
            }
            return false;
        }


    public static boolean isFridaDetected() {
        return detectFridaPort() || isFridaClassPresent() || checkFridaLibraries() || detectFridaEnvVars();
    }

    private static boolean detectFridaPort() {
        try {
            new Socket("127.0.0.1", 27042).close(); // Frida default port
            Log.w("RootCheckUtil", "Frida server detected on port 27042");
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }

    private static boolean isFridaClassPresent() {
        try {
            Class.forName("re.frida.Server");
            Log.w("RootCheckUtil", "Frida class detected in memory");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    private static boolean checkFridaLibraries() {
        String[] suspiciousLibs = {"frida-agent", "libfrida", "gum-js-loop"};
        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("/proc/" + android.os.Process.myPid() + "/maps"));
            String line;
            while ((line = reader.readLine()) != null) {
                for (String lib : suspiciousLibs) {
                    if (line.contains(lib)) {
                        Log.w("RootCheckUtil", "Frida native library detected: " + lib);
                        return true;
                    }
                }
            }
        } catch (Exception ignored) {}
        return false;
    }

    private static boolean detectFridaEnvVars() {
        try {
            String env = System.getenv("FRIDA");
            if (env != null) {
                Log.w("RootCheckUtil", "Frida environment variable detected: " + env);
                return true;
            }
        } catch (Exception ignored) {}
        return false;
    }

    private static boolean isTracerPidDetected() {
        try (BufferedReader reader = new BufferedReader(new FileReader("/proc/self/status"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("TracerPid:")) {
                    String pid = line.split(":")[1].trim();
                    if (!"0".equals(pid)) {
                        Log.w("RootCheckUtil", "TracerPid active: " + pid);
                        return true;
                    }
                }
            }
        } catch (Exception ignored) {}
        return false;
    }

        private static boolean isEmulator() {
            return Build.FINGERPRINT.startsWith("generic")
                    || Build.MODEL.contains("Emulator")
                    || Build.MANUFACTURER.contains("Genymotion")
                    || Build.BRAND.startsWith("generic")
                    || Build.DEVICE.startsWith("generic")
                    || Build.PRODUCT.contains("sdk");
        }
    }






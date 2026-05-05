package com.modiface.mfecommon.utils;

import android.util.Log;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20788a = "MFEJNIUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f20789b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f20790c;

    public static void a(String str) {
        b();
        b(str);
    }

    private static boolean b() {
        if (f20789b) {
            return true;
        }
        boolean zC = c("gnustl_shared");
        if (!zC) {
            zC = c("c++_shared");
        }
        f20789b = zC;
        if (!zC) {
            Log.e(f20788a, "could not load any default c++ libraries");
        }
        return zC;
    }

    private static boolean c(String str) {
        try {
            b(str);
            return true;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    private static String a() {
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        InputStreamReader inputStreamReader;
        int i11;
        String str = f20790c;
        if (str != null) {
            return str;
        }
        InputStreamReader inputStreamReader2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(new File("/proc/cpuinfo"));
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader, WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
                    } catch (IOException e11) {
                        e = e11;
                        bufferedReader = null;
                    }
                } catch (IOException e12) {
                    e = e12;
                    bufferedReader = null;
                }
            } catch (FileNotFoundException unused) {
                f20790c = "FileNotFoundException";
            }
        } catch (IOException e13) {
            e = e13;
            fileInputStream = null;
            bufferedReader = null;
        }
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                Log.d(f20788a, "read: " + line);
                String lowerCase = line.toLowerCase(Locale.US);
                int iIndexOf = lowerCase.indexOf(":");
                if (iIndexOf > 0) {
                    String strSubstring = lowerCase.substring(iIndexOf + 1);
                    if (!strSubstring.contains("armv7") && !strSubstring.contains("cortex")) {
                        if (strSubstring.contains("x86") || strSubstring.contains("intel")) {
                            f20790c = "x86";
                        } else if (strSubstring.contains("armv6")) {
                            String str2 = f20790c;
                            if (str2 == null || !str2.equals("armv7")) {
                                f20790c = "armv6";
                            }
                        } else if (strSubstring.contains("mips")) {
                            f20790c = "mips";
                        }
                    } else {
                        f20790c = "armv7";
                    }
                    int iIndexOf2 = strSubstring.indexOf("armv");
                    if (iIndexOf2 >= 0) {
                        String strSubstring2 = strSubstring.substring(iIndexOf2);
                        int i12 = 4;
                        while (i12 < strSubstring2.length() && strSubstring2.charAt(i12) >= '0' && strSubstring2.charAt(i12) <= '9') {
                            i12++;
                        }
                        try {
                            i11 = Integer.parseInt(strSubstring2.substring(0, i12).substring(4));
                        } catch (Exception unused2) {
                            i11 = 0;
                        }
                        if (i11 >= 7) {
                            f20790c = "armv7";
                        }
                    }
                }
            } catch (IOException e14) {
                e = e14;
                inputStreamReader2 = inputStreamReader;
                String str3 = "exception: " + e.getMessage();
                f20790c = str3;
                if (str3.length() > 200) {
                    f20790c = f20790c.substring(0, 200) + "..." + f20790c.length();
                }
                try {
                    bufferedReader.close();
                    inputStreamReader2.close();
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
            }
            Log.d(f20788a, "CPU arch = " + f20790c);
            return f20790c;
        }
        if (f20790c == null) {
            f20790c = "not detected";
        }
        bufferedReader.close();
        inputStreamReader.close();
        fileInputStream.close();
        Log.d(f20788a, "CPU arch = " + f20790c);
        return f20790c;
    }

    private static void b(String str) {
        try {
            System.loadLibrary(str + "-" + a());
        } catch (UnsatisfiedLinkError unused) {
            System.loadLibrary(str);
        }
    }
}

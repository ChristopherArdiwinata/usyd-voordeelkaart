package a20;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: WindowsFontDirFinder.java */
/* JADX INFO: loaded from: classes5.dex */
public class h implements b {
    private String b(String str) throws IOException {
        Runtime runtime = Runtime.getRuntime();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader((str.startsWith("Windows 9") ? runtime.exec("command.com /c echo %windir%") : runtime.exec("cmd.exe /c echo %windir%")).getInputStream(), z10.b.f91334a));
        String line = bufferedReader.readLine();
        bufferedReader.close();
        return line;
    }

    @Override // a20.b
    public List<File> a() {
        String strB;
        ArrayList arrayList = new ArrayList();
        try {
            strB = System.getProperty("env.windir");
        } catch (SecurityException unused) {
            strB = null;
        }
        String property = System.getProperty("os.name");
        if (strB == null) {
            try {
                strB = b(property);
            } catch (IOException | SecurityException unused2) {
            }
        }
        if (strB == null || strB.length() <= 2) {
            String str = property.endsWith("NT") ? "WINNT" : "WINDOWS";
            for (char c11 = 'C'; c11 <= 'E'; c11 = (char) (c11 + 1)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(c11);
                sb2.append(":");
                String str2 = File.separator;
                sb2.append(str2);
                sb2.append(str);
                sb2.append(str2);
                sb2.append("FONTS");
                File file = new File(sb2.toString());
                try {
                    if (file.exists() && file.canRead()) {
                        arrayList.add(file);
                        break;
                    }
                } catch (SecurityException unused3) {
                }
            }
            for (char c12 = 'C'; c12 <= 'E'; c12 = (char) (c12 + 1)) {
                File file2 = new File(c12 + ":" + File.separator + "PSFONTS");
                try {
                    if (file2.exists() && file2.canRead()) {
                        arrayList.add(file2);
                    }
                } catch (SecurityException unused4) {
                }
            }
        } else {
            if (strB.endsWith("/")) {
                strB = strB.substring(0, strB.length() - 1);
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strB);
            String str3 = File.separator;
            sb3.append(str3);
            sb3.append("FONTS");
            File file3 = new File(sb3.toString());
            if (file3.exists() && file3.canRead()) {
                arrayList.add(file3);
            }
            File file4 = new File(strB.substring(0, 2) + str3 + "PSFONTS");
            if (file4.exists() && file4.canRead()) {
                arrayList.add(file4);
            }
        }
        try {
            String str4 = System.getenv("LOCALAPPDATA");
            if (str4 != null && !str4.isEmpty()) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(str4);
                String str5 = File.separator;
                sb4.append(str5);
                sb4.append("Microsoft");
                sb4.append(str5);
                sb4.append("Windows");
                sb4.append(str5);
                sb4.append("Fonts");
                File file5 = new File(sb4.toString());
                if (file5.exists() && file5.canRead()) {
                    arrayList.add(file5);
                }
            }
        } catch (SecurityException unused5) {
        }
        return arrayList;
    }
}

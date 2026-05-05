package p20;

import android.util.Log;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: GlyphList.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final d f60115d = c("glyphlist.txt", 4281);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final d f60116e = c("zapfdingbats.txt", OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, String> f60117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, String> f60118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, String> f60119c = new ConcurrentHashMap();

    static {
        try {
            if (System.getProperty("glyphlist_ext") == null) {
            } else {
                throw new UnsupportedOperationException("glyphlist_ext is no longer supported, use GlyphList.DEFAULT.addGlyphs(Properties) instead");
            }
        } catch (SecurityException unused) {
        }
    }

    public d(InputStream inputStream, int i11) throws IOException {
        this.f60117a = new HashMap(i11);
        this.f60118b = new HashMap(i11);
        d(inputStream);
    }

    public static d a() {
        return f60115d;
    }

    public static d b() {
        return f60116e;
    }

    private static d c(String str, int i11) {
        InputStream resourceAsStream;
        String str2 = "com/tom_roush/pdfbox/resources/glyphlist/" + str;
        try {
            try {
                if (c20.b.c()) {
                    resourceAsStream = c20.b.a(str2);
                } else {
                    resourceAsStream = d.class.getResourceAsStream("/" + str2);
                }
                if (resourceAsStream != null) {
                    d dVar = new d(resourceAsStream, i11);
                    i20.a.b(resourceAsStream);
                    return dVar;
                }
                throw new IOException("GlyphList '" + str2 + "' not found");
            } catch (IOException e11) {
                throw new RuntimeException(e11);
            }
        } catch (Throwable th2) {
            i20.a.b(null);
            throw th2;
        }
    }

    private void d(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "ISO-8859-1"));
        while (bufferedReader.ready()) {
            try {
                String line = bufferedReader.readLine();
                if (line != null && !line.startsWith("#")) {
                    String[] strArrSplit = line.split(";");
                    if (strArrSplit.length < 2) {
                        throw new IOException("Invalid glyph list entry: " + line);
                    }
                    String str = strArrSplit[0];
                    String[] strArrSplit2 = strArrSplit[1].split(" ");
                    if (this.f60117a.containsKey(str)) {
                        Log.w("PdfBox-Android", "duplicate value for " + str + " -> " + strArrSplit[1] + " " + this.f60117a.get(str));
                    }
                    int length = strArrSplit2.length;
                    int[] iArr = new int[length];
                    int length2 = strArrSplit2.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < length2) {
                        iArr[i12] = Integer.parseInt(strArrSplit2[i11], 16);
                        i11++;
                        i12++;
                    }
                    String str2 = new String(iArr, 0, length);
                    this.f60117a.put(str, str2);
                    boolean z11 = k.f60131d.b(str) || g.f60125d.b(str) || e.f60121d.b(str) || i.f60129d.b(str) || l.f60133d.b(str);
                    if (!this.f60118b.containsKey(str2) || z11) {
                        this.f60118b.put(str2, str);
                    }
                }
            } catch (Throwable th2) {
                bufferedReader.close();
                throw th2;
            }
        }
        bufferedReader.close();
    }

    public String e(String str) {
        if (str == null) {
            return null;
        }
        String str2 = this.f60117a.get(str);
        if (str2 != null) {
            return str2;
        }
        String strValueOf = this.f60119c.get(str);
        if (strValueOf == null) {
            if (str.indexOf(46) > 0) {
                strValueOf = e(str.substring(0, str.indexOf(46)));
            } else if (str.startsWith("uni") && str.length() == 7) {
                int length = str.length();
                StringBuilder sb2 = new StringBuilder();
                int i11 = 3;
                while (true) {
                    int i12 = i11 + 4;
                    if (i12 > length) {
                        break;
                    }
                    try {
                        int i13 = Integer.parseInt(str.substring(i11, i12), 16);
                        if (i13 <= 55295 || i13 >= 57344) {
                            sb2.append((char) i13);
                        } else {
                            Log.w("PdfBox-Android", "Unicode character name with disallowed code area: " + str);
                        }
                        i11 = i12;
                    } catch (NumberFormatException unused) {
                        Log.w("PdfBox-Android", "Not a number in Unicode character name: " + str);
                    }
                    Log.w("PdfBox-Android", "Not a number in Unicode character name: " + str);
                }
                strValueOf = sb2.toString();
            } else if (str.startsWith("u") && str.length() == 5) {
                try {
                    int i14 = Integer.parseInt(str.substring(1), 16);
                    if (i14 <= 55295 || i14 >= 57344) {
                        strValueOf = String.valueOf((char) i14);
                    } else {
                        Log.w("PdfBox-Android", "Unicode character name with disallowed code area: " + str);
                    }
                } catch (NumberFormatException unused2) {
                    Log.w("PdfBox-Android", "Not a number in Unicode character name: " + str);
                }
            }
            if (strValueOf != null) {
                this.f60119c.put(str, strValueOf);
            }
        }
        return strValueOf;
    }

    public d(d dVar, InputStream inputStream) throws IOException {
        this.f60117a = new HashMap(dVar.f60117a);
        this.f60118b = new HashMap(dVar.f60118b);
        d(inputStream);
    }
}

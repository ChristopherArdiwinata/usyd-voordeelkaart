package o20;

import android.util.Log;
import c20.a;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import x10.f0;

/* JADX INFO: compiled from: FileSystemFontProvider.java */
/* JADX INFO: loaded from: classes5.dex */
final class d extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c> f55557a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f55558b;

    /* JADX INFO: compiled from: FileSystemFontProvider.java */
    class a implements f0.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f55559a;

        a(File file) {
            this.f55559a = file;
        }

        @Override // x10.f0.a
        public void a(x10.g0 g0Var) throws IOException {
            d.this.f(g0Var, this.f55559a);
        }
    }

    /* JADX INFO: compiled from: FileSystemFontProvider.java */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f55561a;

        static {
            int[] iArr = new int[f.values().length];
            f55561a = iArr;
            try {
                iArr[f.PFB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f55561a[f.TTF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f55561a[f.OTF.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: FileSystemFontProvider.java */
    private static class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f55562a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f55563b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final o20.b f55564c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f55565d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final int f55566e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f55567f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f55568g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final int f55569h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final w f55570i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final File f55571j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final d f55572k;

        /* synthetic */ c(File file, f fVar, String str, o20.b bVar, int i11, int i12, int i13, int i14, int i15, byte[] bArr, d dVar, a aVar) {
            this(file, fVar, str, bVar, i11, i12, i13, i14, i15, bArr, dVar);
        }

        private x10.w w(String str, File file) {
            try {
                if (!file.getName().toLowerCase().endsWith(".ttc")) {
                    x10.w wVarJ = new x10.u(false, true).c(file);
                    if (c20.a.b()) {
                        Log.d("PdfBox-Android", "Loaded " + str + " from " + file);
                    }
                    return wVarJ;
                }
                x10.f0 f0Var = new x10.f0(file);
                try {
                    x10.g0 g0VarF = f0Var.f(str);
                    if (g0VarF != null) {
                        return (x10.w) g0VarF;
                    }
                    f0Var.close();
                    throw new IOException("Font " + str + " not found in " + file);
                } catch (IOException e11) {
                    Log.e("PdfBox-Android", e11.getMessage(), e11);
                    f0Var.close();
                    return null;
                }
            } catch (IOException e12) {
                Log.w("PdfBox-Android", "Could not load font file: " + file, e12);
                return null;
            }
        }

        private x10.g0 x(String str, File file) {
            try {
                x10.g0 g0VarZ = z(str, file);
                if (!c20.a.b()) {
                    return g0VarZ;
                }
                Log.d("PdfBox-Android", "Loaded " + str + " from " + file);
                return g0VarZ;
            } catch (IOException e11) {
                Log.w("PdfBox-Android", "Could not load font file: " + file, e11);
                return null;
            }
        }

        private y10.c y(String str, File file) throws Throwable {
            FileInputStream fileInputStream;
            FileInputStream fileInputStream2 = null;
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        y10.c cVarC = y10.c.c(fileInputStream);
                        if (c20.a.b()) {
                            Log.d("PdfBox-Android", "Loaded " + str + " from " + file);
                        }
                        i20.a.b(fileInputStream);
                        return cVarC;
                    } catch (IOException e11) {
                        e = e11;
                        Log.w("PdfBox-Android", "Could not load font file: " + file, e);
                        i20.a.b(fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    i20.a.b(fileInputStream2);
                    throw th;
                }
            } catch (IOException e12) {
                e = e12;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                i20.a.b(fileInputStream2);
                throw th;
            }
        }

        private x10.g0 z(String str, File file) throws IOException {
            if (!file.getName().toLowerCase().endsWith(".ttc")) {
                return new x10.d0(false, true).c(file);
            }
            x10.f0 f0Var = new x10.f0(file);
            try {
                x10.g0 g0VarF = f0Var.f(str);
                if (g0VarF != null) {
                    return g0VarF;
                }
                f0Var.close();
                throw new IOException("Font " + str + " not found in " + file);
            } catch (IOException e11) {
                f0Var.close();
                throw e11;
            }
        }

        @Override // o20.g
        public o20.b a() {
            return this.f55564c;
        }

        @Override // o20.g
        public int c() {
            return this.f55567f;
        }

        @Override // o20.g
        public int d() {
            return this.f55568g;
        }

        @Override // o20.g
        public int e() {
            return this.f55566e;
        }

        @Override // o20.g
        public synchronized r10.b f() {
            r10.b bVarY;
            try {
                r10.b bVarB = this.f55572k.f55558b.b(this);
                if (bVarB != null) {
                    return bVarB;
                }
                int i11 = b.f55561a[this.f55563b.ordinal()];
                if (i11 == 1) {
                    bVarY = y(this.f55562a, this.f55571j);
                } else if (i11 == 2) {
                    bVarY = x(this.f55562a, this.f55571j);
                } else {
                    if (i11 != 3) {
                        throw new RuntimeException("can't happen");
                    }
                    bVarY = w(this.f55562a, this.f55571j);
                }
                if (bVarY != null) {
                    this.f55572k.f55558b.a(this, bVarY);
                }
                return bVarY;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // o20.g
        public f g() {
            return this.f55563b;
        }

        @Override // o20.g
        public int h() {
            return this.f55569h;
        }

        @Override // o20.g
        public w i() {
            return this.f55570i;
        }

        @Override // o20.g
        public String j() {
            return this.f55562a;
        }

        @Override // o20.g
        public int k() {
            return this.f55565d;
        }

        @Override // o20.g
        public String toString() {
            return super.toString() + " " + this.f55571j;
        }

        private c(File file, f fVar, String str, o20.b bVar, int i11, int i12, int i13, int i14, int i15, byte[] bArr, d dVar) {
            this.f55571j = file;
            this.f55563b = fVar;
            this.f55562a = str;
            this.f55564c = bVar;
            this.f55565d = i11;
            this.f55566e = i12;
            this.f55567f = i13;
            this.f55568g = i14;
            this.f55569h = i15;
            this.f55570i = (bArr == null || bArr.length < 10) ? null : new w(bArr);
            this.f55572k = dVar;
        }
    }

    /* JADX INFO: renamed from: o20.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FileSystemFontProvider.java */
    private static final class C0867d extends c {
        /* synthetic */ C0867d(File file, f fVar, String str, a aVar) {
            this(file, fVar, str);
        }

        private C0867d(File file, f fVar, String str) {
            super(file, fVar, str, null, 0, 0, 0, 0, 0, null, null, null);
        }
    }

    d(e eVar) throws Throwable {
        this.f55558b = eVar;
        if (c20.a.a() == a.EnumC0182a.NONE) {
            return;
        }
        if (c20.a.a() == a.EnumC0182a.MINIMUM) {
            try {
                e(new File("/system/fonts/DroidSans.ttf"));
                e(new File("/system/fonts/DroidSans-Bold.ttf"));
                e(new File("/system/fonts/DroidSansMono.ttf"));
                return;
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        try {
            if (c20.a.b()) {
                Log.d("PdfBox-Android", "Will search the local system for fonts");
            }
            List<URI> listC = new a20.c().c();
            ArrayList arrayList = new ArrayList(listC.size());
            Iterator<URI> it = listC.iterator();
            while (it.hasNext()) {
                arrayList.add(new File(it.next()));
            }
            if (c20.a.b()) {
                Log.d("PdfBox-Android", "Found " + arrayList.size() + " fonts on the local system");
            }
            if (arrayList.isEmpty()) {
                return;
            }
            List<c> listJ = j(arrayList);
            if (listJ != null && !listJ.isEmpty()) {
                this.f55557a.addAll(listJ);
                return;
            }
            Log.w("PdfBox-Android", "Building on-disk font cache, this may take a while");
            l(arrayList);
            k();
            Log.w("PdfBox-Android", "Finished building on-disk font cache, found " + this.f55557a.size() + " fonts");
        } catch (AccessControlException e12) {
            Log.e("PdfBox-Android", "Error accessing the file system", e12);
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0013: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:20), block:B:8:0x0013 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d(java.io.File r7) throws java.lang.Throwable {
        /*
            r6 = this;
            r0 = 0
            x10.f0 r1 = new x10.f0     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
            r1.<init>(r7)     // Catch: java.lang.Throwable -> L17 java.io.IOException -> L19
            o20.d$a r0 = new o20.d$a     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L15
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L15
            r1.g(r0)     // Catch: java.lang.Throwable -> L12 java.io.IOException -> L15
            r1.close()
            return
        L12:
            r7 = move-exception
            r0 = r1
            goto L39
        L15:
            r0 = move-exception
            goto L1d
        L17:
            r7 = move-exception
            goto L39
        L19:
            r1 = move-exception
            r5 = r1
            r1 = r0
            r0 = r5
        L1d:
            java.lang.String r2 = "PdfBox-Android"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12
            r3.<init>()     // Catch: java.lang.Throwable -> L12
            java.lang.String r4 = "Could not load font file: "
            r3.append(r4)     // Catch: java.lang.Throwable -> L12
            r3.append(r7)     // Catch: java.lang.Throwable -> L12
            java.lang.String r7 = r3.toString()     // Catch: java.lang.Throwable -> L12
            android.util.Log.w(r2, r7, r0)     // Catch: java.lang.Throwable -> L12
            if (r1 == 0) goto L38
            r1.close()
        L38:
            return
        L39:
            if (r0 == 0) goto L3e
            r0.close()
        L3e:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o20.d.d(java.io.File):void");
    }

    private void e(File file) throws IOException {
        try {
            if (file.getPath().toLowerCase().endsWith(".otf")) {
                f(new x10.u(false, true).c(file), file);
            } else {
                f(new x10.d0(false, true).c(file), file);
            }
        } catch (IOException e11) {
            Log.w("PdfBox-Android", "Could not load font file: " + file, e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010e A[Catch: all -> 0x004f, IOException -> 0x0104, TryCatch #3 {IOException -> 0x0104, blocks: (B:37:0x00f8, B:44:0x010e, B:46:0x011b, B:48:0x0160), top: B:80:0x00ae }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void f(x10.g0 r21, java.io.File r22) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o20.d.f(x10.g0, java.io.File):void");
    }

    private void g(File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = new FileInputStream(file);
        try {
            try {
                y10.c cVarC = y10.c.c(fileInputStream2);
                a aVar = null;
                if (cVarC.getName() == null) {
                    this.f55557a.add(new C0867d(file, f.PFB, "*skipnoname*", aVar));
                    Log.w("PdfBox-Android", "Missing 'name' entry for PostScript name in font " + file);
                    fileInputStream2.close();
                    return;
                }
                if (cVarC.getName().contains("|")) {
                    this.f55557a.add(new C0867d(file, f.PFB, "*skippipeinname*", aVar));
                    Log.w("PdfBox-Android", "Skipping font with '|' in name " + cVarC.getName() + " in file " + file);
                    fileInputStream2.close();
                    return;
                }
                fileInputStream = fileInputStream2;
                try {
                    this.f55557a.add(new c(file, f.PFB, cVarC.getName(), null, -1, -1, 0, 0, -1, null, this, null));
                    if (c20.a.b()) {
                        Log.d("PdfBox-Android", "PFB: '" + cVarC.getName() + "' / '" + cVarC.i() + "' / '" + cVarC.j() + "'");
                    }
                    fileInputStream.close();
                } catch (IOException e11) {
                    e = e11;
                    Log.w("PdfBox-Android", "Could not load font file: " + file, e);
                    fileInputStream.close();
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2.close();
                throw th;
            }
        } catch (IOException e12) {
            e = e12;
            fileInputStream = fileInputStream2;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2.close();
            throw th;
        }
    }

    private File h() {
        String property = System.getProperty("pdfbox.fontcache");
        if (i(property)) {
            property = System.getProperty("user.home");
            if (i(property)) {
                property = System.getProperty("java.io.tmpdir");
            }
        }
        return new File(property, ".pdfbox.cache");
    }

    private static boolean i(String str) {
        return (str != null && new File(str).isDirectory() && new File(str).canWrite()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private List<c> j(List<File> list) throws Throwable {
        File fileH;
        boolean zExists;
        BufferedReader bufferedReader;
        List<c> list2;
        BufferedReader bufferedReader2;
        List<c> list3;
        o20.b bVar;
        int i11;
        byte[] bArr;
        HashSet hashSet = new HashSet(list.size());
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().getAbsolutePath());
        }
        ArrayList arrayList = new ArrayList();
        char c11 = 0;
        try {
            fileH = h();
            try {
                zExists = fileH.exists();
            } catch (SecurityException unused) {
                zExists = false;
            }
        } catch (SecurityException unused2) {
            fileH = null;
        }
        if (zExists) {
            try {
                bufferedReader2 = new BufferedReader(new FileReader(fileH));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            String[] strArrSplit = line.split("\\|", 10);
                            if (strArrSplit.length < 10) {
                                Log.w("PdfBox-Android", "Incorrect line '" + line + "' in font disk cache is skipped");
                            } else {
                                String str = strArrSplit[c11];
                                f fVarValueOf = f.valueOf(strArrSplit[1]);
                                if (strArrSplit[2].length() > 0) {
                                    String[] strArrSplit2 = strArrSplit[2].split("-");
                                    bVar = new o20.b(strArrSplit2[c11], strArrSplit2[1], Integer.parseInt(strArrSplit2[2]));
                                } else {
                                    bVar = null;
                                }
                                if (strArrSplit[3].length() > 0) {
                                    list2 = null;
                                    try {
                                        i11 = (int) Long.parseLong(strArrSplit[3], 16);
                                    } catch (IOException e11) {
                                        e = e11;
                                        Log.w("PdfBox-Android", "Error loading font cache, will be re-built", e);
                                        i20.a.b(bufferedReader2);
                                        return list2;
                                    }
                                } else {
                                    list2 = null;
                                    i11 = -1;
                                }
                                int i12 = strArrSplit[4].length() > 0 ? (int) Long.parseLong(strArrSplit[4], 16) : -1;
                                int i13 = (int) Long.parseLong(strArrSplit[5], 16);
                                int i14 = (int) Long.parseLong(strArrSplit[6], 16);
                                int i15 = strArrSplit[7].length() > 0 ? (int) Long.parseLong(strArrSplit[7], 16) : -1;
                                if (strArrSplit[8].length() > 0) {
                                    byte[] bArr2 = new byte[10];
                                    int i16 = 0;
                                    for (int i17 = 10; i16 < i17; i17 = 10) {
                                        int i18 = i16 * 2;
                                        bArr2[i16] = (byte) (Integer.parseInt(strArrSplit[8].substring(i18, i18 + 2), 16) & 255);
                                        i16++;
                                        i12 = i12;
                                    }
                                    bArr = bArr2;
                                } else {
                                    bArr = list2;
                                }
                                int i19 = i12;
                                File file = new File(strArrSplit[9]);
                                if (file.exists()) {
                                    arrayList.add(new c(file, fVarValueOf, str, bVar, i11, i19, i13, i14, i15, bArr, this, null));
                                } else {
                                    Log.d("PdfBox-Android", "Font file " + file.getAbsolutePath() + " not found, skipped");
                                }
                                hashSet.remove(file.getAbsolutePath());
                                c11 = 0;
                            }
                        } catch (IOException e12) {
                            e = e12;
                            list2 = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                        i20.a.b(bufferedReader);
                        throw th;
                    }
                }
                list3 = null;
                i20.a.b(bufferedReader2);
            } catch (IOException e13) {
                e = e13;
                list2 = null;
                bufferedReader2 = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                i20.a.b(bufferedReader);
                throw th;
            }
        } else {
            list3 = null;
        }
        if (hashSet.isEmpty()) {
            return arrayList;
        }
        Log.w("PdfBox-Android", "New fonts found, font cache will be re-built");
        return list3;
    }

    private void k() throws Throwable {
        BufferedWriter bufferedWriter;
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new FileWriter(h()));
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e11) {
            e = e11;
        } catch (SecurityException unused) {
            i20.a.b(null);
            return;
        }
        try {
            for (c cVar : this.f55557a) {
                bufferedWriter.write(cVar.f55562a.trim());
                bufferedWriter.write("|");
                bufferedWriter.write(cVar.f55563b.toString());
                bufferedWriter.write("|");
                if (cVar.f55564c != null) {
                    bufferedWriter.write(cVar.f55564c.b() + '-' + cVar.f55564c.a() + '-' + cVar.f55564c.c());
                }
                bufferedWriter.write("|");
                if (cVar.f55565d > -1) {
                    bufferedWriter.write(Integer.toHexString(cVar.f55565d));
                }
                bufferedWriter.write("|");
                if (cVar.f55566e > -1) {
                    bufferedWriter.write(Integer.toHexString(cVar.f55566e));
                }
                bufferedWriter.write("|");
                bufferedWriter.write(Integer.toHexString(cVar.f55567f));
                bufferedWriter.write("|");
                bufferedWriter.write(Integer.toHexString(cVar.f55568g));
                bufferedWriter.write("|");
                if (cVar.f55569h > -1) {
                    bufferedWriter.write(Integer.toHexString(cVar.f55569h));
                }
                bufferedWriter.write("|");
                if (cVar.f55570i != null) {
                    byte[] bArrB = cVar.f55570i.b();
                    for (int i11 = 0; i11 < 10; i11++) {
                        String hexString = Integer.toHexString(bArrB[i11]);
                        if (hexString.length() == 1) {
                            bufferedWriter.write(48);
                        }
                        bufferedWriter.write(hexString);
                    }
                }
                bufferedWriter.write("|");
                bufferedWriter.write(cVar.f55571j.getAbsolutePath());
                bufferedWriter.newLine();
            }
            i20.a.b(bufferedWriter);
        } catch (IOException e12) {
            e = e12;
            bufferedWriter2 = bufferedWriter;
            Log.w("PdfBox-Android", "Could not write to font cache", e);
            Log.w("PdfBox-Android", "Installed fonts information will have to be reloaded for each start");
            Log.w("PdfBox-Android", "You can assign a directory to the 'pdfbox.fontcache' property");
            i20.a.b(bufferedWriter2);
        } catch (Throwable th3) {
            th = th3;
            bufferedWriter2 = bufferedWriter;
            i20.a.b(bufferedWriter2);
            throw th;
        }
    }

    private void l(List<File> list) throws Throwable {
        for (File file : list) {
            try {
                String lowerCase = file.getPath().toLowerCase();
                if (lowerCase.endsWith(".ttf") || lowerCase.endsWith(".otf")) {
                    e(file);
                } else if (lowerCase.endsWith(".ttc") || lowerCase.endsWith(".otc")) {
                    d(file);
                } else if (lowerCase.endsWith(".pfb")) {
                    g(file);
                }
            } catch (IOException e11) {
                Log.w("PdfBox-Android", "Error parsing font " + file.getPath(), e11);
            }
        }
    }

    @Override // o20.l
    public List<? extends g> a() {
        return this.f55557a;
    }
}

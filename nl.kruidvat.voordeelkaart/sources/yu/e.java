package yu;

import androidx.annotation.NonNull;
import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import su.a0;
import su.m;
import uu.o;
import vu.f0;
import wu.j;

/* JADX INFO: compiled from: CrashlyticsReportPersistence.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Charset f91208e = Charset.forName(Constants.ENCODING);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f91209f = 15;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final j f91210g = new j();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Comparator<? super File> f91211h = new Comparator() { // from class: yu.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final FilenameFilter f91212i = new FilenameFilter() { // from class: yu.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicInteger f91213a = new AtomicInteger(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f91214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final av.j f91215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f91216d;

    public e(g gVar, av.j jVar, m mVar) {
        this.f91214b = gVar;
        this.f91215c = jVar;
        this.f91216d = mVar;
    }

    private void A(String str, long j11) {
        boolean z11;
        List<File> listR = this.f91214b.r(str, f91212i);
        if (listR.isEmpty()) {
            pu.g.f().i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listR);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z11 = false;
            for (File file : listR) {
                try {
                    arrayList.add(f91210g.j(y(file)));
                } catch (IOException e11) {
                    pu.g.f().l("Could not add event to report for " + file, e11);
                }
                if (z11 || s(file.getName())) {
                    z11 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            B(this.f91214b.q(str, "report"), arrayList, j11, z11, o.k(str, this.f91214b), this.f91216d.d(str));
        } else {
            pu.g.f().k("Could not parse event files for session " + str);
        }
    }

    private void B(@NonNull File file, @NonNull List<f0.e.d> list, long j11, boolean z11, String str, String str2) {
        try {
            j jVar = f91210g;
            f0 f0VarR = jVar.L(y(file)).v(j11, z11, str).p(str2).r(list);
            f0.e eVarN = f0VarR.n();
            if (eVarN == null) {
                return;
            }
            pu.g.f().b("appQualitySessionId: " + str2);
            D(z11 ? this.f91214b.l(eVarN.i()) : this.f91214b.n(eVarN.i()), jVar.M(f0VarR));
        } catch (IOException e11) {
            pu.g.f().l("Could not synthesize final report file for " + file, e11);
        }
    }

    private int C(String str, int i11) {
        List<File> listR = this.f91214b.r(str, new FilenameFilter() { // from class: yu.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return e.t(file, str2);
            }
        });
        Collections.sort(listR, new Comparator() { // from class: yu.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.v((File) obj, (File) obj2);
            }
        });
        return f(listR, i11);
    }

    private static void D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f91208e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private static void E(File file, String str, long j11) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f91208e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(h(j11));
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private SortedSet<String> e(String str) {
        this.f91214b.d();
        SortedSet<String> sortedSetP = p();
        if (str != null) {
            sortedSetP.remove(str);
        }
        if (sortedSetP.size() > 8) {
            while (sortedSetP.size() > 8) {
                String strLast = sortedSetP.last();
                pu.g.f().b("Removing session over cap: " + strLast);
                this.f91214b.e(strLast);
                sortedSetP.remove(strLast);
            }
        }
        return sortedSetP;
    }

    private static int f(List<File> list, int i11) {
        int size = list.size();
        for (File file : list) {
            if (size <= i11) {
                break;
            }
            g.u(file);
            size--;
        }
        return size;
    }

    private void g() {
        int i11 = this.f91215c.b().f9268a.f9280b;
        List<File> listN = n();
        int size = listN.size();
        if (size <= i11) {
            return;
        }
        Iterator<File> it = listN.subList(i11, size).iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    private static long h(long j11) {
        return j11 * 1000;
    }

    private void j(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    @NonNull
    private static String m(int i11, boolean z11) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i11)) + (z11 ? "_" : "");
    }

    private List<File> n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f91214b.m());
        arrayList.addAll(this.f91214b.j());
        Comparator<? super File> comparator = f91211h;
        Collections.sort(arrayList, comparator);
        List<File> listO = this.f91214b.o();
        Collections.sort(listO, comparator);
        arrayList.addAll(listO);
        return arrayList;
    }

    @NonNull
    private static String o(@NonNull String str) {
        return str.substring(0, f91209f);
    }

    private static boolean s(@NonNull String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(@NonNull File file, @NonNull String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int v(@NonNull File file, @NonNull File file2) {
        return o(file.getName()).compareTo(o(file2.getName()));
    }

    @NonNull
    private static String y(@NonNull File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i11 = fileInputStream.read(bArr);
                if (i11 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f91208e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    private void z(@NonNull File file, @NonNull f0.d dVar, @NonNull String str, f0.a aVar) {
        String strD = this.f91216d.d(str);
        try {
            j jVar = f91210g;
            D(this.f91214b.i(str), jVar.M(jVar.L(y(file)).u(dVar).q(aVar).p(strD)));
        } catch (IOException e11) {
            pu.g.f().l("Could not synthesize final native report file for " + file, e11);
        }
    }

    public void i() {
        j(this.f91214b.o());
        j(this.f91214b.m());
        j(this.f91214b.j());
    }

    public void k(String str, long j11) {
        for (String str2 : e(str)) {
            pu.g.f().i("Finalizing report for session " + str2);
            A(str2, j11);
            this.f91214b.e(str2);
        }
        g();
    }

    public void l(String str, f0.d dVar, f0.a aVar) {
        File fileQ = this.f91214b.q(str, "report");
        pu.g.f().b("Writing native session report for " + str + " to file: " + fileQ);
        z(fileQ, dVar, str, aVar);
    }

    public SortedSet<String> p() {
        return new TreeSet(this.f91214b.f()).descendingSet();
    }

    public long q(String str) {
        return this.f91214b.q(str, "start-time").lastModified();
    }

    public boolean r() {
        return (this.f91214b.o().isEmpty() && this.f91214b.m().isEmpty() && this.f91214b.j().isEmpty()) ? false : true;
    }

    @NonNull
    public List<a0> u() {
        List<File> listN = n();
        ArrayList arrayList = new ArrayList();
        for (File file : listN) {
            try {
                arrayList.add(a0.a(f91210g.L(y(file)), file.getName(), file));
            } catch (IOException e11) {
                pu.g.f().l("Could not load report file " + file + "; deleting", e11);
                file.delete();
            }
        }
        return arrayList;
    }

    public void w(@NonNull f0.e.d dVar, @NonNull String str, boolean z11) {
        int i11 = this.f91215c.b().f9268a.f9279a;
        try {
            D(this.f91214b.q(str, m(this.f91213a.getAndIncrement(), z11)), f91210g.k(dVar));
        } catch (IOException e11) {
            pu.g.f().l("Could not persist event for session " + str, e11);
        }
        C(str, i11);
    }

    public void x(@NonNull f0 f0Var) {
        f0.e eVarN = f0Var.n();
        if (eVarN == null) {
            pu.g.f().b("Could not get session for report");
            return;
        }
        String strI = eVarN.i();
        try {
            D(this.f91214b.q(strI, "report"), f91210g.M(f0Var));
            E(this.f91214b.q(strI, "start-time"), "", eVarN.l());
        } catch (IOException e11) {
            pu.g.f().c("Could not persist report for session " + strI, e11);
        }
    }
}

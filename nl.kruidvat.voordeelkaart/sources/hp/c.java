package hp;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ClassStack.java */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final c f35573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Class<?> f35574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<l> f35575c;

    public c(Class<?> cls) {
        this(null, cls);
    }

    public void a(l lVar) {
        if (this.f35575c == null) {
            this.f35575c = new ArrayList<>();
        }
        this.f35575c.add(lVar);
    }

    public c b(Class<?> cls) {
        return new c(this, cls);
    }

    public c c(Class<?> cls) {
        if (this.f35574b == cls) {
            return this;
        }
        for (c cVar = this.f35573a; cVar != null; cVar = cVar.f35573a) {
            if (cVar.f35574b == cls) {
                return cVar;
            }
        }
        return null;
    }

    public void d(ro.k kVar) {
        ArrayList<l> arrayList = this.f35575c;
        if (arrayList != null) {
            Iterator<l> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().d0(kVar);
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[ClassStack (self-refs: ");
        ArrayList<l> arrayList = this.f35575c;
        sb2.append(arrayList == null ? com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2 : String.valueOf(arrayList.size()));
        sb2.append(')');
        for (c cVar = this; cVar != null; cVar = cVar.f35573a) {
            sb2.append(' ');
            sb2.append(cVar.f35574b.getName());
        }
        sb2.append(']');
        return sb2.toString();
    }

    private c(c cVar, Class<?> cls) {
        this.f35573a = cVar;
        this.f35574b = cls;
    }
}

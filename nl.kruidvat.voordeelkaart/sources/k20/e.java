package k20;

import android.util.Log;
import com.adyen.checkout.components.core.Address;
import g20.i;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: PDPageTree.java */
/* JADX INFO: loaded from: classes5.dex */
public class e implements l20.c, Iterable<d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g20.d f43020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k20.b f43021b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<g20.d> f43022c = new HashSet();

    /* JADX INFO: compiled from: PDPageTree.java */
    private final class b implements Iterator<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Queue<g20.d> f43023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<g20.d> f43024b;

        private void a(g20.d dVar) {
            if (e.this.j(dVar)) {
                for (g20.d dVar2 : e.this.i(dVar)) {
                    if (this.f43024b.contains(dVar2)) {
                        Log.e("PdfBox-Android", "This page tree node has already been visited");
                    } else {
                        if (dVar2.A0(i.A6)) {
                            this.f43024b.add(dVar2);
                        }
                        a(dVar2);
                    }
                }
                return;
            }
            i iVar = i.f31009l8;
            i iVar2 = i.Oa;
            if (iVar.equals(dVar.d1(iVar2))) {
                this.f43023a.add(dVar);
                return;
            }
            Log.e("PdfBox-Android", "Page skipped due to an invalid or missing type " + dVar.d1(iVar2));
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public d next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            g20.d dVarPoll = this.f43023a.poll();
            e.l(dVarPoll);
            return new d(dVarPoll, e.this.f43021b != null ? e.this.f43021b.k() : null);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f43023a.isEmpty();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b(g20.d dVar) {
            this.f43023a = new ArrayDeque();
            this.f43024b = new HashSet();
            a(dVar);
            this.f43024b = null;
        }
    }

    e(g20.d dVar, k20.b bVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("page tree root cannot be null");
        }
        if (i.f31009l8.equals(dVar.d1(i.Oa))) {
            g20.a aVar = new g20.a();
            aVar.A0(dVar);
            g20.d dVar2 = new g20.d();
            this.f43020a = dVar2;
            dVar2.x2(i.A6, aVar);
            dVar2.v2(i.f31155z3, 1);
        } else {
            this.f43020a = dVar;
        }
        this.f43021b = bVar;
    }

    public static g20.b h(g20.d dVar, i iVar) {
        g20.b bVarU1 = dVar.U1(iVar);
        if (bVarU1 != null) {
            return bVarU1;
        }
        g20.b bVarV1 = dVar.V1(i.f31096t8, i.f30998k8);
        if (!(bVarV1 instanceof g20.d)) {
            return null;
        }
        g20.d dVar2 = (g20.d) bVarV1;
        if (i.f31053p8.equals(dVar2.U1(i.Oa))) {
            return h(dVar2, iVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<g20.d> i(g20.d dVar) {
        ArrayList arrayList = new ArrayList();
        g20.a aVarB1 = dVar.b1(i.A6);
        if (aVarB1 != null) {
            int size = aVarB1.size();
            for (int i11 = 0; i11 < size; i11++) {
                g20.b bVarR1 = aVarB1.R1(i11);
                if (bVarR1 instanceof g20.d) {
                    arrayList.add((g20.d) bVarR1);
                } else {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("COSDictionary expected, but got ");
                    sb2.append(bVarR1 == null ? Address.ADDRESS_NULL_PLACEHOLDER : bVarR1.getClass().getSimpleName());
                    Log.w("PdfBox-Android", sb2.toString());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean j(g20.d dVar) {
        if (dVar != null) {
            return dVar.d1(i.Oa) == i.f31053p8 || dVar.A0(i.A6);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(g20.d dVar) {
        i iVar = i.Oa;
        i iVarD1 = dVar.d1(iVar);
        if (iVarD1 == null) {
            dVar.x2(iVar, i.f31009l8);
        } else {
            if (i.f31009l8.equals(iVarD1)) {
                return;
            }
            throw new IllegalStateException("Expected 'Page' but found " + iVarD1);
        }
    }

    @Override // l20.c
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g20.d d0() {
        return this.f43020a;
    }

    public int g() {
        return this.f43020a.c2(i.f31155z3, 0);
    }

    @Override // java.lang.Iterable
    public Iterator<d> iterator() {
        return new b(this.f43020a);
    }
}

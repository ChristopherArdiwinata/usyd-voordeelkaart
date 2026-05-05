package la;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import la.l;

/* JADX INFO: compiled from: TransitionSet.java */
/* JADX INFO: loaded from: classes3.dex */
public class w extends l {
    ArrayList<l> Z1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    private boolean f47191a2;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    int f47192b2;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    boolean f47193c2;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    private int f47194d2;

    /* JADX INFO: renamed from: e2, reason: collision with root package name */
    private l[] f47195e2;

    /* JADX INFO: compiled from: TransitionSet.java */
    class a extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ l f47196a;

        a(l lVar) {
            this.f47196a = lVar;
        }

        @Override // la.s, la.l.h
        public void f(l lVar) {
            this.f47196a.n0();
            lVar.j0(this);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    class b extends s {
        b() {
        }

        @Override // la.s, la.l.h
        public void h(l lVar) {
            w.this.Z1.remove(lVar);
            if (w.this.P()) {
                return;
            }
            w.this.e0(l.i.f47180c, false);
            w wVar = w.this;
            wVar.L = true;
            wVar.e0(l.i.f47179b, false);
        }
    }

    /* JADX INFO: compiled from: TransitionSet.java */
    static class c extends s {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        w f47199a;

        c(w wVar) {
            this.f47199a = wVar;
        }

        @Override // la.s, la.l.h
        public void f(l lVar) {
            w wVar = this.f47199a;
            int i11 = wVar.f47192b2 - 1;
            wVar.f47192b2 = i11;
            if (i11 == 0) {
                wVar.f47193c2 = false;
                wVar.v();
            }
            lVar.j0(this);
        }

        @Override // la.s, la.l.h
        public void l(l lVar) {
            w wVar = this.f47199a;
            if (wVar.f47193c2) {
                return;
            }
            wVar.z0();
            this.f47199a.f47193c2 = true;
        }
    }

    public w() {
        this.Z1 = new ArrayList<>();
        this.f47191a2 = true;
        this.f47193c2 = false;
        this.f47194d2 = 0;
    }

    private void G0(l lVar) {
        this.Z1.add(lVar);
        lVar.f47153r = this;
    }

    private int J0(long j11) {
        for (int i11 = 1; i11 < this.Z1.size(); i11++) {
            if (this.Z1.get(i11).f47156x1 > j11) {
                return i11 - 1;
            }
        }
        return this.Z1.size() - 1;
    }

    private void M0(l[] lVarArr) {
        Arrays.fill(lVarArr, (Object) null);
        this.f47195e2 = lVarArr;
    }

    private void S0() {
        c cVar = new c(this);
        Iterator<l> it = this.Z1.iterator();
        while (it.hasNext()) {
            it.next().c(cVar);
        }
        this.f47192b2 = this.Z1.size();
    }

    private l[] T0() {
        l[] lVarArr = this.f47195e2;
        this.f47195e2 = null;
        if (lVarArr == null) {
            lVarArr = new l[this.Z1.size()];
        }
        return (l[]) this.Z1.toArray(lVarArr);
    }

    @Override // la.l
    String B0(String str) {
        String strB0 = super.B0(str);
        for (int i11 = 0; i11 < this.Z1.size(); i11++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strB0);
            sb2.append("\n");
            sb2.append(this.Z1.get(i11).B0(str + "  "));
            strB0 = sb2.toString();
        }
        return strB0;
    }

    @Override // la.l
    /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
    public w c(l.h hVar) {
        return (w) super.c(hVar);
    }

    @Override // la.l
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public w d(View view) {
        for (int i11 = 0; i11 < this.Z1.size(); i11++) {
            this.Z1.get(i11).d(view);
        }
        return (w) super.d(view);
    }

    public w F0(l lVar) {
        G0(lVar);
        long j11 = this.f47137c;
        if (j11 >= 0) {
            lVar.s0(j11);
        }
        if ((this.f47194d2 & 1) != 0) {
            lVar.u0(y());
        }
        if ((this.f47194d2 & 2) != 0) {
            D();
            lVar.x0(null);
        }
        if ((this.f47194d2 & 4) != 0) {
            lVar.w0(C());
        }
        if ((this.f47194d2 & 8) != 0) {
            lVar.t0(x());
        }
        return this;
    }

    public l H0(int i11) {
        if (i11 < 0 || i11 >= this.Z1.size()) {
            return null;
        }
        return this.Z1.get(i11);
    }

    public int I0() {
        return this.Z1.size();
    }

    @Override // la.l
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public w j0(l.h hVar) {
        return (w) super.j0(hVar);
    }

    @Override // la.l
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public w k0(View view) {
        for (int i11 = 0; i11 < this.Z1.size(); i11++) {
            this.Z1.get(i11).k0(view);
        }
        return (w) super.k0(view);
    }

    @Override // la.l
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
    public w s0(long j11) {
        ArrayList<l> arrayList;
        super.s0(j11);
        if (this.f47137c >= 0 && (arrayList = this.Z1) != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.Z1.get(i11).s0(j11);
            }
        }
        return this;
    }

    @Override // la.l
    /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
    public w u0(TimeInterpolator timeInterpolator) {
        this.f47194d2 |= 1;
        ArrayList<l> arrayList = this.Z1;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.Z1.get(i11).u0(timeInterpolator);
            }
        }
        return (w) super.u0(timeInterpolator);
    }

    @Override // la.l
    boolean P() {
        for (int i11 = 0; i11 < this.Z1.size(); i11++) {
            if (this.Z1.get(i11).P()) {
                return true;
            }
        }
        return false;
    }

    @Override // la.l
    public boolean Q() {
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (!this.Z1.get(i11).Q()) {
                return false;
            }
        }
        return true;
    }

    public w Q0(int i11) {
        if (i11 == 0) {
            this.f47191a2 = true;
            return this;
        }
        if (i11 == 1) {
            this.f47191a2 = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i11);
    }

    @Override // la.l
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public w y0(long j11) {
        return (w) super.y0(j11);
    }

    @Override // la.l
    protected void cancel() {
        super.cancel();
        l[] lVarArrT0 = T0();
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            lVarArrT0[i11].cancel();
        }
        M0(lVarArrT0);
    }

    @Override // la.l
    public void g0(View view) {
        super.g0(view);
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.Z1.get(i11).g0(view);
        }
    }

    @Override // la.l
    void i0() {
        this.f47139d1 = 0L;
        b bVar = new b();
        for (int i11 = 0; i11 < this.Z1.size(); i11++) {
            l lVar = this.Z1.get(i11);
            lVar.c(bVar);
            lVar.i0();
            long jM = lVar.M();
            if (this.f47191a2) {
                this.f47139d1 = Math.max(this.f47139d1, jM);
            } else {
                long j11 = this.f47139d1;
                lVar.f47156x1 = j11;
                this.f47139d1 = j11 + jM;
            }
        }
    }

    @Override // la.l
    public void l(y yVar) {
        if (T(yVar.f47202b)) {
            for (l lVar : this.Z1) {
                if (lVar.T(yVar.f47202b)) {
                    lVar.l(yVar);
                    yVar.f47203c.add(lVar);
                }
            }
        }
    }

    @Override // la.l
    public void l0(View view) {
        super.l0(view);
        l[] lVarArrT0 = T0();
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            lVarArrT0[i11].l0(view);
        }
        M0(lVarArrT0);
    }

    @Override // la.l
    void n(y yVar) {
        super.n(yVar);
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.Z1.get(i11).n(yVar);
        }
    }

    @Override // la.l
    protected void n0() {
        if (this.Z1.isEmpty()) {
            z0();
            v();
            return;
        }
        S0();
        if (this.f47191a2) {
            Iterator<l> it = this.Z1.iterator();
            while (it.hasNext()) {
                it.next().n0();
            }
            return;
        }
        for (int i11 = 1; i11 < this.Z1.size(); i11++) {
            this.Z1.get(i11 - 1).c(new a(this.Z1.get(i11)));
        }
        l lVar = this.Z1.get(0);
        if (lVar != null) {
            lVar.n0();
        }
    }

    @Override // la.l
    public void o(y yVar) {
        if (T(yVar.f47202b)) {
            for (l lVar : this.Z1) {
                if (lVar.T(yVar.f47202b)) {
                    lVar.o(yVar);
                    yVar.f47203c.add(lVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // la.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void q0(long r20, long r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r3 = r22
            long r5 = r0.M()
            la.w r7 = r0.f47153r
            r8 = 0
            if (r7 == 0) goto L22
            int r7 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r7 >= 0) goto L18
            int r7 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r7 < 0) goto Lc2
        L18:
            int r7 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r7 <= 0) goto L22
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 <= 0) goto L22
            goto Lc2
        L22:
            int r7 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r10 = 0
            r11 = 1
            if (r7 >= 0) goto L2a
            r12 = r11
            goto L2b
        L2a:
            r12 = r10
        L2b:
            int r13 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r13 < 0) goto L33
            int r14 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r14 < 0) goto L3b
        L33:
            int r14 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r14 > 0) goto L42
            int r14 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r14 <= 0) goto L42
        L3b:
            r0.L = r10
            la.l$i r14 = la.l.i.f47178a
            r0.e0(r14, r12)
        L42:
            boolean r14 = r0.f47191a2
            if (r14 == 0) goto L5f
        L46:
            java.util.ArrayList<la.l> r7 = r0.Z1
            int r7 = r7.size()
            if (r10 >= r7) goto L5c
            java.util.ArrayList<la.l> r7 = r0.Z1
            java.lang.Object r7 = r7.get(r10)
            la.l r7 = (la.l) r7
            r7.q0(r1, r3)
            int r10 = r10 + 1
            goto L46
        L5c:
            r16 = r8
            goto La7
        L5f:
            int r10 = r0.J0(r3)
            if (r7 < 0) goto L8a
        L65:
            java.util.ArrayList<la.l> r7 = r0.Z1
            int r7 = r7.size()
            if (r10 >= r7) goto L5c
            java.util.ArrayList<la.l> r7 = r0.Z1
            java.lang.Object r7 = r7.get(r10)
            la.l r7 = (la.l) r7
            long r14 = r7.f47156x1
            r16 = r8
            long r8 = r1 - r14
            int r18 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r18 >= 0) goto L80
            goto La7
        L80:
            long r14 = r3 - r14
            r7.q0(r8, r14)
            int r10 = r10 + 1
            r8 = r16
            goto L65
        L8a:
            r16 = r8
        L8c:
            if (r10 < 0) goto La7
            java.util.ArrayList<la.l> r7 = r0.Z1
            java.lang.Object r7 = r7.get(r10)
            la.l r7 = (la.l) r7
            long r8 = r7.f47156x1
            long r14 = r1 - r8
            long r8 = r3 - r8
            r7.q0(r14, r8)
            int r7 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r7 < 0) goto La4
            goto La7
        La4:
            int r10 = r10 + (-1)
            goto L8c
        La7:
            la.w r7 = r0.f47153r
            if (r7 == 0) goto Lc2
            int r1 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r1 <= 0) goto Lb3
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 <= 0) goto Lb9
        Lb3:
            if (r13 >= 0) goto Lc2
            int r2 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r2 < 0) goto Lc2
        Lb9:
            if (r1 <= 0) goto Lbd
            r0.L = r11
        Lbd:
            la.l$i r1 = la.l.i.f47179b
            r0.e0(r1, r12)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: la.w.q0(long, long):void");
    }

    @Override // la.l
    /* JADX INFO: renamed from: r */
    public l clone() {
        w wVar = (w) super.clone();
        wVar.Z1 = new ArrayList<>();
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            wVar.G0(this.Z1.get(i11).clone());
        }
        return wVar;
    }

    @Override // la.l
    void t(ViewGroup viewGroup, z zVar, z zVar2, ArrayList<y> arrayList, ArrayList<y> arrayList2) {
        long jG = G();
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            l lVar = this.Z1.get(i11);
            if (jG > 0 && (this.f47191a2 || i11 == 0)) {
                long jG2 = lVar.G();
                if (jG2 > 0) {
                    lVar.y0(jG2 + jG);
                } else {
                    lVar.y0(jG);
                }
            }
            lVar.t(viewGroup, zVar, zVar2, arrayList, arrayList2);
        }
    }

    @Override // la.l
    public void t0(l.e eVar) {
        super.t0(eVar);
        this.f47194d2 |= 8;
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.Z1.get(i11).t0(eVar);
        }
    }

    @Override // la.l
    public void w0(g gVar) {
        super.w0(gVar);
        this.f47194d2 |= 4;
        if (this.Z1 != null) {
            for (int i11 = 0; i11 < this.Z1.size(); i11++) {
                this.Z1.get(i11).w0(gVar);
            }
        }
    }

    @Override // la.l
    public void x0(u uVar) {
        super.x0(uVar);
        this.f47194d2 |= 2;
        int size = this.Z1.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.Z1.get(i11).x0(uVar);
        }
    }

    public w(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Z1 = new ArrayList<>();
        this.f47191a2 = true;
        this.f47193c2 = false;
        this.f47194d2 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, k.f47131i);
        Q0(d7.k.k(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionOrdering", 0, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}

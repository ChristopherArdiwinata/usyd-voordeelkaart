package androidx.fragment.app;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.p0;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: classes3.dex */
final class a extends p0 implements FragmentManager.n {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final FragmentManager f7008t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f7009u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    int f7010v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f7011w;

    a(@NonNull FragmentManager fragmentManager) {
        super(fragmentManager.w0(), fragmentManager.z0() != null ? fragmentManager.z0().getContext().getClassLoader() : null);
        this.f7010v = -1;
        this.f7011w = false;
        this.f7008t = fragmentManager;
    }

    void A() {
        for (int size = this.f7161c.size() - 1; size >= 0; size--) {
            p0.a aVar = this.f7161c.get(size);
            Fragment fragment = aVar.f7179b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f7011w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(FragmentManager.s1(this.f7166h));
                fragment.setSharedElementNames(this.f7175q, this.f7174p);
            }
            switch (aVar.f7178a) {
                case 1:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.x1(fragment, true);
                    this.f7008t.l1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f7178a);
                case 3:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.B1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.x1(fragment, true);
                    this.f7008t.J0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.p(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.x1(fragment, true);
                    this.f7008t.z(fragment);
                    break;
                case 8:
                    this.f7008t.z1(null);
                    break;
                case 9:
                    this.f7008t.z1(fragment);
                    break;
                case 10:
                    aVar.f7186i = fragment.mMaxState;
                    this.f7008t.y1(fragment, aVar.f7185h);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.fragment.app.Fragment B(java.util.ArrayList<androidx.fragment.app.Fragment> r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList<androidx.fragment.app.p0$a> r5 = r0.f7161c
            int r5 = r5.size()
            if (r4 >= r5) goto Lbe
            java.util.ArrayList<androidx.fragment.app.p0$a> r5 = r0.f7161c
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.p0$a r5 = (androidx.fragment.app.p0.a) r5
            int r6 = r5.f7178a
            r7 = 1
            if (r6 == r7) goto Lb6
            r8 = 2
            r9 = 0
            r10 = 3
            r11 = 9
            if (r6 == r8) goto L5a
            if (r6 == r10) goto L43
            r8 = 6
            if (r6 == r8) goto L43
            r8 = 7
            if (r6 == r8) goto Lb6
            r8 = 8
            if (r6 == r8) goto L31
            goto Lbb
        L31:
            java.util.ArrayList<androidx.fragment.app.p0$a> r6 = r0.f7161c
            androidx.fragment.app.p0$a r8 = new androidx.fragment.app.p0$a
            r8.<init>(r11, r3, r7)
            r6.add(r4, r8)
            r5.f7180c = r7
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f7179b
            goto Lbb
        L43:
            androidx.fragment.app.Fragment r6 = r5.f7179b
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f7179b
            if (r5 != r3) goto Lbb
            java.util.ArrayList<androidx.fragment.app.p0$a> r3 = r0.f7161c
            androidx.fragment.app.p0$a r6 = new androidx.fragment.app.p0$a
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r9
            goto Lbb
        L5a:
            androidx.fragment.app.Fragment r6 = r5.f7179b
            int r8 = r6.mContainerId
            int r12 = r1.size()
            int r12 = r12 - r7
            r13 = 0
        L64:
            if (r12 < 0) goto La4
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.mContainerId
            if (r15 != r8) goto La1
            if (r14 != r6) goto L74
            r13 = r7
            goto La1
        L74:
            if (r14 != r3) goto L83
            java.util.ArrayList<androidx.fragment.app.p0$a> r3 = r0.f7161c
            androidx.fragment.app.p0$a r15 = new androidx.fragment.app.p0$a
            r15.<init>(r11, r14, r7)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r9
        L83:
            androidx.fragment.app.p0$a r15 = new androidx.fragment.app.p0$a
            r15.<init>(r10, r14, r7)
            int r2 = r5.f7181d
            r15.f7181d = r2
            int r2 = r5.f7183f
            r15.f7183f = r2
            int r2 = r5.f7182e
            r15.f7182e = r2
            int r2 = r5.f7184g
            r15.f7184g = r2
            java.util.ArrayList<androidx.fragment.app.p0$a> r2 = r0.f7161c
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r7
        La1:
            int r12 = r12 + (-1)
            goto L64
        La4:
            if (r13 == 0) goto Lae
            java.util.ArrayList<androidx.fragment.app.p0$a> r2 = r0.f7161c
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lbb
        Lae:
            r5.f7178a = r7
            r5.f7180c = r7
            r1.add(r6)
            goto Lbb
        Lb6:
            androidx.fragment.app.Fragment r2 = r5.f7179b
            r1.add(r2)
        Lbb:
            int r4 = r4 + r7
            goto L7
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.B(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    public String C() {
        return this.f7169k;
    }

    public void D() {
        if (this.f7177s != null) {
            for (int i11 = 0; i11 < this.f7177s.size(); i11++) {
                this.f7177s.get(i11).run();
            }
            this.f7177s = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.fragment.app.Fragment E(java.util.ArrayList<androidx.fragment.app.Fragment> r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList<androidx.fragment.app.p0$a> r0 = r5.f7161c
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList<androidx.fragment.app.p0$a> r2 = r5.f7161c
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.p0$a r2 = (androidx.fragment.app.p0.a) r2
            int r3 = r2.f7178a
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.Lifecycle$State r3 = r2.f7185h
            r2.f7186i = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f7179b
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f7179b
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f7179b
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.a.E(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    @Override // androidx.fragment.app.FragmentManager.n
    public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (FragmentManager.M0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f7167i) {
            return true;
        }
        this.f7008t.i(this);
        return true;
    }

    @Override // androidx.fragment.app.p0
    public int h() {
        return w(false, true);
    }

    @Override // androidx.fragment.app.p0
    public int i() {
        return w(true, true);
    }

    @Override // androidx.fragment.app.p0
    public void j() {
        l();
        this.f7008t.e0(this, false);
    }

    @Override // androidx.fragment.app.p0
    public void k() {
        l();
        this.f7008t.e0(this, true);
    }

    @Override // androidx.fragment.app.p0
    void m(int i11, Fragment fragment, String str, int i12) {
        super.m(i11, fragment, str, i12);
        fragment.mFragmentManager = this.f7008t;
    }

    @Override // androidx.fragment.app.p0
    @NonNull
    public p0 n(@NonNull Fragment fragment) {
        FragmentManager fragmentManager = fragment.mFragmentManager;
        if (fragmentManager == null || fragmentManager == this.f7008t) {
            return super.n(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.p0
    @NonNull
    public p0 s(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.mFragmentManager) == null || fragmentManager == this.f7008t) {
            return super.s(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f7010v >= 0) {
            sb2.append(" #");
            sb2.append(this.f7010v);
        }
        if (this.f7169k != null) {
            sb2.append(" ");
            sb2.append(this.f7169k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    void u(int i11) {
        if (this.f7167i) {
            if (FragmentManager.M0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i11);
            }
            int size = this.f7161c.size();
            for (int i12 = 0; i12 < size; i12++) {
                p0.a aVar = this.f7161c.get(i12);
                Fragment fragment = aVar.f7179b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i11;
                    if (FragmentManager.M0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f7179b + " to " + aVar.f7179b.mBackStackNesting);
                    }
                }
            }
        }
    }

    void v() {
        int size = this.f7161c.size() - 1;
        while (size >= 0) {
            p0.a aVar = this.f7161c.get(size);
            if (aVar.f7180c) {
                if (aVar.f7178a == 8) {
                    aVar.f7180c = false;
                    this.f7161c.remove(size - 1);
                    size--;
                } else {
                    int i11 = aVar.f7179b.mContainerId;
                    aVar.f7178a = 2;
                    aVar.f7180c = false;
                    for (int i12 = size - 1; i12 >= 0; i12--) {
                        p0.a aVar2 = this.f7161c.get(i12);
                        if (aVar2.f7180c && aVar2.f7179b.mContainerId == i11) {
                            this.f7161c.remove(i12);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    int w(boolean z11, boolean z12) {
        if (this.f7009u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.M0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new v0("FragmentManager"));
            x("  ", printWriter);
            printWriter.close();
        }
        this.f7009u = true;
        if (this.f7167i) {
            this.f7010v = this.f7008t.n();
        } else {
            this.f7010v = -1;
        }
        if (z12) {
            this.f7008t.b0(this, z11);
        }
        return this.f7010v;
    }

    public void x(String str, PrintWriter printWriter) {
        y(str, printWriter, true);
    }

    public void y(String str, PrintWriter printWriter, boolean z11) {
        String str2;
        if (z11) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f7169k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f7010v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f7009u);
            if (this.f7166h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f7166h));
            }
            if (this.f7162d != 0 || this.f7163e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7162d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7163e));
            }
            if (this.f7164f != 0 || this.f7165g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7164f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7165g));
            }
            if (this.f7170l != 0 || this.f7171m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7170l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f7171m);
            }
            if (this.f7172n != 0 || this.f7173o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7172n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f7173o);
            }
        }
        if (this.f7161c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f7161c.size();
        for (int i11 = 0; i11 < size; i11++) {
            p0.a aVar = this.f7161c.get(i11);
            switch (aVar.f7178a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f7178a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i11);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f7179b);
            if (z11) {
                if (aVar.f7181d != 0 || aVar.f7182e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f7181d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f7182e));
                }
                if (aVar.f7183f != 0 || aVar.f7184g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f7183f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f7184g));
                }
            }
        }
    }

    void z() {
        int size = this.f7161c.size();
        for (int i11 = 0; i11 < size; i11++) {
            p0.a aVar = this.f7161c.get(i11);
            Fragment fragment = aVar.f7179b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f7011w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f7166h);
                fragment.setSharedElementNames(this.f7174p, this.f7175q);
            }
            switch (aVar.f7178a) {
                case 1:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.x1(fragment, false);
                    this.f7008t.j(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f7178a);
                case 3:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.l1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.J0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.x1(fragment, false);
                    this.f7008t.B1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.z(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f7181d, aVar.f7182e, aVar.f7183f, aVar.f7184g);
                    this.f7008t.x1(fragment, false);
                    this.f7008t.p(fragment);
                    break;
                case 8:
                    this.f7008t.z1(fragment);
                    break;
                case 9:
                    this.f7008t.z1(null);
                    break;
                case 10:
                    aVar.f7185h = fragment.mMaxState;
                    this.f7008t.y1(fragment, aVar.f7186i);
                    break;
            }
        }
    }

    a(@NonNull a aVar) {
        super(aVar.f7008t.w0(), aVar.f7008t.z0() != null ? aVar.f7008t.z0().getContext().getClassLoader() : null, aVar);
        this.f7010v = -1;
        this.f7011w = false;
        this.f7008t = aVar.f7008t;
        this.f7009u = aVar.f7009u;
        this.f7010v = aVar.f7010v;
        this.f7011w = aVar.f7011w;
    }
}

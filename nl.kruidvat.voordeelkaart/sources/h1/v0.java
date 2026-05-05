package h1;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.camera.core.ImageCaptureException;
import b1.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: ProcessingRequest.java */
/* JADX INFO: loaded from: classes.dex */
class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    l1 f33536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.h f33537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0.h f33538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f33539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f33540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f33541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Matrix f33542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a1 f33543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f33544j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final com.google.common.util.concurrent.f<Void> f33546l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f33547m = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final List<Integer> f33545k = new ArrayList();

    v0(i1.v0 v0Var, l1 l1Var, a1 a1Var, com.google.common.util.concurrent.f<Void> fVar, int i11) {
        this.f33535a = i11;
        this.f33536b = l1Var;
        this.f33537c = l1Var.m();
        this.f33538d = l1Var.o();
        this.f33541g = l1Var.k();
        this.f33540f = l1Var.n();
        this.f33539e = l1Var.i();
        this.f33542h = l1Var.p();
        this.f33543i = a1Var;
        this.f33544j = String.valueOf(v0Var.hashCode());
        List<androidx.camera.core.impl.j> listA = v0Var.a();
        Objects.requireNonNull(listA);
        Iterator<androidx.camera.core.impl.j> it = listA.iterator();
        while (it.hasNext()) {
            this.f33545k.add(Integer.valueOf(it.next().getId()));
        }
        this.f33546l = fVar;
    }

    com.google.common.util.concurrent.f<Void> a() {
        return this.f33546l;
    }

    Rect b() {
        return this.f33539e;
    }

    int c() {
        return this.f33541g;
    }

    p0.h d() {
        return this.f33537c;
    }

    public int e() {
        return this.f33535a;
    }

    int f() {
        return this.f33540f;
    }

    p0.h g() {
        return this.f33538d;
    }

    Matrix h() {
        return this.f33542h;
    }

    List<Integer> i() {
        return this.f33545k;
    }

    String j() {
        return this.f33544j;
    }

    l1 k() {
        return this.f33536b;
    }

    boolean l() {
        return this.f33543i.isAborted();
    }

    boolean m() {
        d();
        g();
        return true;
    }

    void n(ImageCaptureException imageCaptureException) {
        this.f33543i.e(imageCaptureException);
    }

    void o(int i11) {
        if (this.f33547m != i11) {
            this.f33547m = i11;
            this.f33543i.onCaptureProcessProgressed(i11);
        }
    }

    void p() {
        this.f33543i.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(androidx.camera.core.o oVar) {
        this.f33543i.d(oVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r(p0.i iVar) {
        this.f33543i.g(iVar);
    }

    void s() {
        if (this.f33547m != -1) {
            o(100);
        }
        this.f33543i.f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void t(Bitmap bitmap) {
        this.f33543i.a(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(ImageCaptureException imageCaptureException) {
        this.f33543i.c(imageCaptureException);
    }
}

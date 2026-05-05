package w20;

import o20.q;

/* JADX INFO: compiled from: PDTextState.java */
/* JADX INFO: loaded from: classes5.dex */
public class d implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private q f82480e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f82481f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f82476a = 0.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f82477b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f82478c = 100.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f82479d = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f82482g = f.FILL;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f82483h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f82484i = true;

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e11) {
            throw new RuntimeException(e11);
        }
    }

    public float b() {
        return this.f82476a;
    }

    public q c() {
        return this.f82480e;
    }

    public float d() {
        return this.f82481f;
    }

    public float e() {
        return this.f82478c;
    }

    public float i() {
        return this.f82479d;
    }

    public float j() {
        return this.f82483h;
    }

    public float k() {
        return this.f82477b;
    }

    public void l(float f11) {
        this.f82476a = f11;
    }

    public void m(q qVar) {
        this.f82480e = qVar;
    }

    public void n(float f11) {
        this.f82481f = f11;
    }

    public void o(float f11) {
        this.f82478c = f11;
    }

    public void p(boolean z11) {
        this.f82484i = z11;
    }

    public void q(float f11) {
        this.f82479d = f11;
    }

    public void r(f fVar) {
        this.f82482g = fVar;
    }

    public void s(float f11) {
        this.f82483h = f11;
    }

    public void t(float f11) {
        this.f82477b = f11;
    }
}

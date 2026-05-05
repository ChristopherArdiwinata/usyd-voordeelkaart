package gg0;

import cg0.n;

/* JADX INFO: loaded from: classes6.dex */
public class b extends n implements a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cg0.b f32380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f32381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f32382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f32383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f32384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f32385g;

    public b(cg0.b bVar) {
        super(bVar);
        this.f32380b = bVar;
        int iA = bVar.a();
        this.f32381c = iA;
        this.f32382d = new byte[iA];
        this.f32383e = new byte[iA];
        this.f32384f = new byte[iA];
        this.f32385g = 0;
    }

    public static a b(cg0.b bVar) {
        return new b(bVar);
    }

    @Override // cg0.b
    public int a() {
        return this.f32380b.a();
    }
}

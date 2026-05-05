package pi0;

import ri0.h;
import ri0.i;
import ri0.k;

/* JADX INFO: loaded from: classes6.dex */
public class b extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f61532c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f61533d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ri0.b f61534e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f61535f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f61536g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ri0.a f61537h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private i[] f61538i;

    public b(int i11, int i12, ri0.b bVar, i iVar, ri0.a aVar, h hVar, String str) {
        super(true, str);
        this.f61532c = i11;
        this.f61533d = i12;
        this.f61534e = bVar;
        this.f61535f = iVar;
        this.f61537h = aVar;
        this.f61536g = hVar;
        this.f61538i = new k(bVar, iVar).c();
    }

    public ri0.b c() {
        return this.f61534e;
    }

    public i d() {
        return this.f61535f;
    }

    public int e() {
        return this.f61533d;
    }

    public int f() {
        return this.f61532c;
    }

    public h g() {
        return this.f61536g;
    }

    public b(int i11, int i12, ri0.b bVar, i iVar, h hVar, String str) {
        this(i11, i12, bVar, iVar, ri0.c.a(bVar, iVar), hVar, str);
    }
}

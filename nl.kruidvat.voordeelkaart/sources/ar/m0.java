package ar;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class m0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final i f9036i = i.d("optional-module-barcode", "com.google.android.gms.vision.barcode");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9037a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f9039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final rx.n f9040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final sr.j f9041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final sr.j f9042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f9043g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f9044h;

    public m0(Context context, final rx.n nVar, f0 f0Var, String str) {
        new HashMap();
        new HashMap();
        this.f9037a = context.getPackageName();
        this.f9038b = rx.c.a(context);
        this.f9040d = nVar;
        this.f9039c = f0Var;
        w0.a();
        this.f9043g = str;
        this.f9041e = rx.g.a().b(new Callable() { // from class: ar.k0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f9030a.a();
            }
        });
        rx.g gVarA = rx.g.a();
        Objects.requireNonNull(nVar);
        this.f9042f = gVarA.b(new Callable() { // from class: ar.l0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return nVar.a();
            }
        });
        i iVar = f9036i;
        this.f9044h = iVar.containsKey(str) ? DynamiteModule.c(context, (String) iVar.get(str)) : -1;
    }

    final /* synthetic */ String a() throws Exception {
        return kq.n.a().b(this.f9043g);
    }
}

package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s3 f15245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    t4 f15246b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final c f15247c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final bh f15248d;

    public c1() {
        s3 s3Var = new s3();
        this.f15245a = s3Var;
        this.f15246b = s3Var.f15649b.c();
        this.f15247c = new c();
        this.f15248d = new bh();
        s3Var.f15651d.a("internal.registerCallback", new Callable() { // from class: com.google.android.gms.internal.measurement.b0
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f15229a.g();
            }
        });
        s3Var.f15651d.a("internal.eventLogger", new Callable() { // from class: com.google.android.gms.internal.measurement.a
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return new w8(this.f15212a.f15247c);
            }
        });
    }

    public final void a(String str, Callable callable) {
        this.f15245a.f15651d.a(str, callable);
    }

    public final boolean b(b bVar) throws zzd {
        try {
            c cVar = this.f15247c;
            cVar.b(bVar);
            this.f15245a.f15650c.e("runtime.counter", new i(Double.valueOf(0.0d)));
            this.f15248d.b(this.f15246b.c(), cVar);
            if (c()) {
                return true;
            }
            return d();
        } catch (Throwable th2) {
            throw new zzd(th2);
        }
    }

    public final boolean c() {
        c cVar = this.f15247c;
        return !cVar.c().equals(cVar.a());
    }

    public final boolean d() {
        return !this.f15247c.f().isEmpty();
    }

    public final c e() {
        return this.f15247c;
    }

    public final void f(x7 x7Var) throws zzd {
        j jVar;
        try {
            s3 s3Var = this.f15245a;
            this.f15246b = s3Var.f15649b.c();
            if (s3Var.a(this.f15246b, (b8[]) x7Var.E().toArray(new b8[0])) instanceof h) {
                throw new IllegalStateException("Program loading failed");
            }
            for (u7 u7Var : x7Var.F().E()) {
                List listF = u7Var.F();
                String strE = u7Var.E();
                Iterator it = listF.iterator();
                while (it.hasNext()) {
                    p pVarA = s3Var.a(this.f15246b, (b8) it.next());
                    if (!(pVarA instanceof m)) {
                        throw new IllegalArgumentException("Invalid rule definition");
                    }
                    t4 t4Var = this.f15246b;
                    if (t4Var.d(strE)) {
                        p pVarH = t4Var.h(strE);
                        if (!(pVarH instanceof j)) {
                            throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(strE)));
                        }
                        jVar = (j) pVarH;
                    } else {
                        jVar = null;
                    }
                    if (jVar == null) {
                        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(strE)));
                    }
                    jVar.j(this.f15246b, Collections.singletonList(pVarA));
                }
            }
        } catch (Throwable th2) {
            throw new zzd(th2);
        }
    }

    final /* synthetic */ j g() {
        return new xg(this.f15248d);
    }
}

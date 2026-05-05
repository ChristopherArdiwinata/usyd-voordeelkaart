package com.google.firebase.crashlytics;

import android.content.Context;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.google.firebase.f;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import pu.d;
import pu.g;
import pu.k;
import su.d0;
import su.i0;
import su.m;
import su.x;
import tu.i;
import xw.b;
import zv.e;

/* JADX INFO: compiled from: FirebaseCrashlytics.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final x f19032a;

    private a(@NonNull x xVar) {
        this.f19032a = xVar;
    }

    @NonNull
    public static a b() {
        a aVar = (a) f.l().j(a.class);
        if (aVar != null) {
            return aVar;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    static a c(@NonNull f fVar, @NonNull e eVar, @NonNull yv.a<pu.a> aVar, @NonNull yv.a<cu.a> aVar2, @NonNull yv.a<uw.a> aVar3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        Context contextK = fVar.k();
        String packageName = contextK.getPackageName();
        g.f().g("Initializing Firebase Crashlytics " + x.l() + " for " + packageName);
        i iVar = new i(executorService, executorService2);
        yu.g gVar = new yu.g(contextK);
        d0 d0Var = new d0(fVar);
        i0 i0Var = new i0(contextK, packageName, eVar, d0Var);
        d dVar = new d(aVar);
        ou.d dVar2 = new ou.d(aVar2);
        m mVar = new m(d0Var, gVar);
        b.e(mVar);
        x xVar = new x(fVar, i0Var, dVar, d0Var, dVar2.e(), dVar2.d(), gVar, mVar, new k(aVar3), iVar);
        String strC = fVar.n().c();
        String strM = su.i.m(contextK);
        List<su.f> listJ = su.i.j(contextK);
        g.f().b("Mapping file ID is: " + strM);
        for (su.f fVar2 : listJ) {
            g.f().b(String.format("Build id for %s on %s: %s", fVar2.c(), fVar2.a(), fVar2.b()));
        }
        try {
            su.a aVarA = su.a.a(contextK, i0Var, strC, strM, listJ, new pu.f(contextK));
            g.f().i("Installer package name is: " + aVarA.f69453d);
            av.g gVarL = av.g.l(contextK, strC, i0Var, new xu.b(), aVarA.f69455f, aVarA.f69456g, gVar, d0Var);
            gVarL.p(iVar).e(executorService3, new sr.f() { // from class: ou.g
                @Override // sr.f
                public final void d(Exception exc) {
                    pu.g.f().e("Error fetching settings.", exc);
                }
            });
            if (xVar.r(aVarA, gVarL)) {
                xVar.j(gVarL);
            }
            return new a(xVar);
        } catch (PackageManager.NameNotFoundException e11) {
            g.f().e("Error retrieving app package info.", e11);
            return null;
        }
    }

    public void d(@NonNull String str) {
        this.f19032a.n(str);
    }

    public void e(@NonNull Throwable th2) {
        if (th2 == null) {
            g.f().k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f19032a.o(th2, Collections.EMPTY_MAP);
        }
    }

    public void f(boolean z11) {
        this.f19032a.s(Boolean.valueOf(z11));
    }
}

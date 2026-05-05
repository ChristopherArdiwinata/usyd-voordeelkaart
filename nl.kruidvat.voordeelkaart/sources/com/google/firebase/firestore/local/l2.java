package com.google.firebase.firestore.local;

import android.database.Cursor;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: SQLiteOverlayMigrationManager.java */
/* JADX INFO: loaded from: classes4.dex */
public class l2 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f19227a;

    public l2(o2 o2Var) {
        this.f19227a = o2Var;
    }

    public static /* synthetic */ void a(l2 l2Var) {
        if (l2Var.f()) {
            Set<String> setE = l2Var.e();
            e1 e1VarH = l2Var.f19227a.h();
            Iterator<String> it = setE.iterator();
            while (it.hasNext()) {
                lv.j jVar = new lv.j(it.next());
                o2 o2Var = l2Var.f19227a;
                v0 v0VarE = o2Var.e(jVar, o2Var.d(jVar));
                HashSet hashSet = new HashSet();
                Iterator<qv.g> it2 = v0VarE.j().iterator();
                while (it2.hasNext()) {
                    hashSet.addAll(it2.next().f());
                }
                new o(e1VarH, v0VarE, l2Var.f19227a.b(jVar), l2Var.f19227a.d(jVar)).i(hashSet);
            }
            l2Var.g();
        }
    }

    public static /* synthetic */ void c(Boolean[] boolArr, Cursor cursor) {
        try {
            if (y0.f19405b.equals(cursor.getString(0))) {
                boolArr[0] = Boolean.TRUE;
            }
        } catch (IllegalArgumentException e11) {
            throw vv.b.a("SQLitePersistence.DataMigration failed to parse: %s", e11);
        }
    }

    private void d() {
        this.f19227a.l("build overlays", new Runnable() { // from class: com.google.firebase.firestore.local.i2
            @Override // java.lang.Runnable
            public final void run() {
                l2.a(this.f19196a);
            }
        });
    }

    private Set<String> e() {
        final HashSet hashSet = new HashSet();
        this.f19227a.B("SELECT DISTINCT uid FROM mutation_queues").e(new vv.k() { // from class: com.google.firebase.firestore.local.k2
            @Override // vv.k
            public final void accept(Object obj) {
                hashSet.add(((Cursor) obj).getString(0));
            }
        });
        return hashSet;
    }

    private void g() {
        this.f19227a.u("DELETE FROM data_migrations WHERE migration_name = ?", y0.f19405b);
    }

    boolean f() {
        final Boolean[] boolArr = {Boolean.FALSE};
        this.f19227a.B("SELECT migration_name FROM data_migrations").e(new vv.k() { // from class: com.google.firebase.firestore.local.j2
            @Override // vv.k
            public final void accept(Object obj) {
                l2.c(boolArr, (Cursor) obj);
            }
        });
        return boolArr[0].booleanValue();
    }

    @Override // com.google.firebase.firestore.local.w0
    public void run() {
        d();
    }
}

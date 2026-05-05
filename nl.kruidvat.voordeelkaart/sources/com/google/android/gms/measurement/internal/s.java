package com.google.android.gms.measurement.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f16618c;

    public s(u uVar, String str) {
        Objects.requireNonNull(uVar);
        this.f16618c = uVar;
        kq.q.f(str);
        this.f16616a = str;
        this.f16617b = -1L;
    }

    public final List a() {
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f16618c.u0().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime"}, "app_id = ? and rowid > ?", new String[]{this.f16616a, String.valueOf(this.f16617b)}, null, null, "rowid", "1000");
                if (cursorQuery.moveToFirst()) {
                    do {
                        long j11 = cursorQuery.getLong(0);
                        long j12 = cursorQuery.getLong(3);
                        boolean z11 = cursorQuery.getLong(5) == 1;
                        byte[] blob = cursorQuery.getBlob(4);
                        if (j11 > this.f16617b) {
                            this.f16617b = j11;
                        }
                        try {
                            com.google.android.gms.internal.measurement.m6 m6Var = (com.google.android.gms.internal.measurement.m6) td.W(com.google.android.gms.internal.measurement.n6.O(), blob);
                            String string = cursorQuery.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            m6Var.H(string);
                            m6Var.L(cursorQuery.getLong(2));
                            arrayList.add(new r(j11, j12, z11, (com.google.android.gms.internal.measurement.n6) m6Var.s()));
                        } catch (IOException e11) {
                            this.f16618c.f16952a.a().o().c("Data loss. Failed to merge raw event. appId", p5.x(this.f16616a), e11);
                        }
                    } while (cursorQuery.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } catch (SQLiteException e12) {
                this.f16618c.f16952a.a().o().c("Data loss. Error querying raw events batch. appId", p5.x(this.f16616a), e12);
            }
            return arrayList;
        } finally {
            if (0 != 0) {
                cursorQuery.close();
            }
        }
    }

    public s(u uVar, String str, long j11) {
        Objects.requireNonNull(uVar);
        this.f16618c = uVar;
        kq.q.f(str);
        this.f16616a = str;
        this.f16617b = uVar.b0("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j11)}, -1L);
    }
}

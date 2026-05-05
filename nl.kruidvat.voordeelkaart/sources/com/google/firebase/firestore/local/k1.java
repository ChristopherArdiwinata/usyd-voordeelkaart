package com.google.firebase.firestore.local;

import android.database.Cursor;
import com.google.firebase.firestore.local.o2;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;

/* JADX INFO: compiled from: SQLiteDocumentOverlayCache.java */
/* JADX INFO: loaded from: classes4.dex */
public class k1 implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f19210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f19212c;

    public k1(o2 o2Var, p pVar, lv.j jVar) {
        this.f19210a = o2Var;
        this.f19211b = pVar;
        this.f19212c = jVar.b() ? jVar.a() : "";
    }

    public static /* synthetic */ void e(k1 k1Var, byte[] bArr, int i11, Map map) {
        qv.k kVarI = k1Var.i(bArr, i11);
        synchronized (map) {
            map.put(kVarI.b(), kVarI);
        }
    }

    public static /* synthetic */ void g(k1 k1Var, int[] iArr, String[] strArr, String[] strArr2, vv.j jVar, Map map, Cursor cursor) {
        k1Var.getClass();
        iArr[0] = cursor.getInt(1);
        strArr[0] = cursor.getString(2);
        strArr2[0] = cursor.getString(3);
        k1Var.j(jVar, map, cursor);
    }

    private qv.k i(byte[] bArr, int i11) {
        try {
            return qv.k.a(i11, this.f19211b.d(cx.y.w0(bArr)));
        } catch (InvalidProtocolBufferException e11) {
            throw vv.b.a("Overlay failed to parse: %s", e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(vv.j jVar, final Map<pv.k, qv.k> map, Cursor cursor) {
        final byte[] blob = cursor.getBlob(0);
        final int i11 = cursor.getInt(1);
        Runnable runnable = new Runnable() { // from class: com.google.firebase.firestore.local.h1
            @Override // java.lang.Runnable
            public final void run() {
                k1.e(this.f19174a, blob, i11, map);
            }
        };
        if (cursor.isFirst() && cursor.isLast()) {
            runnable.run();
        } else {
            jVar.c(runnable);
        }
    }

    private void k(final Map<pv.k, qv.k> map, final vv.j jVar, pv.t tVar, List<Object> list) {
        if (list.isEmpty()) {
            return;
        }
        o2.b bVar = new o2.b(this.f19210a, "SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_path = ? AND document_id IN (", Arrays.asList(this.f19212c, f.c(tVar)), list, ")");
        while (bVar.d()) {
            bVar.e().e(new vv.k() { // from class: com.google.firebase.firestore.local.g1
                @Override // vv.k
                public final void accept(Object obj) {
                    this.f19167a.j(jVar, map, (Cursor) obj);
                }
            });
        }
    }

    private void l(int i11, pv.k kVar, qv.f fVar) {
        this.f19210a.u("INSERT OR REPLACE INTO document_overlays (uid, collection_group, collection_path, document_id, largest_batch_id, overlay_mutation) VALUES (?, ?, ?, ?, ?, ?)", this.f19212c, kVar.k(), f.c(kVar.n().r()), kVar.n().l(), Integer.valueOf(i11), this.f19211b.k(fVar).toByteArray());
    }

    @Override // com.google.firebase.firestore.local.b
    public void a(int i11) {
        this.f19210a.u("DELETE FROM document_overlays WHERE uid = ? AND largest_batch_id = ?", this.f19212c, Integer.valueOf(i11));
    }

    @Override // com.google.firebase.firestore.local.b
    public void b(int i11, Map<pv.k, qv.f> map) {
        for (Map.Entry<pv.k, qv.f> entry : map.entrySet()) {
            pv.k key = entry.getKey();
            l(i11, key, (qv.f) vv.s.d(entry.getValue(), "null value for key: %s", key));
        }
    }

    @Override // com.google.firebase.firestore.local.b
    public Map<pv.k, qv.k> c(SortedSet<pv.k> sortedSet) {
        vv.b.c(sortedSet.comparator() == null, "getOverlays() requires natural order", new Object[0]);
        HashMap map = new HashMap();
        vv.j jVar = new vv.j();
        pv.t tVarL = pv.t.f61979b;
        ArrayList arrayList = new ArrayList();
        for (pv.k kVar : sortedSet) {
            if (!tVarL.equals(kVar.l())) {
                k(map, jVar, tVarL, arrayList);
                tVarL = kVar.l();
                arrayList.clear();
            }
            arrayList.add(kVar.m());
        }
        k(map, jVar, tVarL, arrayList);
        jVar.b();
        return map;
    }

    @Override // com.google.firebase.firestore.local.b
    public Map<pv.k, qv.k> d(String str, int i11, int i12) {
        final HashMap map = new HashMap();
        final String[] strArr = new String[1];
        final String[] strArr2 = new String[1];
        final int[] iArr = new int[1];
        final vv.j jVar = new vv.j();
        this.f19210a.B("SELECT overlay_mutation, largest_batch_id, collection_path, document_id  FROM document_overlays WHERE uid = ? AND collection_group = ? AND largest_batch_id > ? ORDER BY largest_batch_id, collection_path, document_id LIMIT ?").b(this.f19212c, str, Integer.valueOf(i11), Integer.valueOf(i12)).e(new vv.k() { // from class: com.google.firebase.firestore.local.i1
            @Override // vv.k
            public final void accept(Object obj) {
                k1.g(this.f19190a, iArr, strArr, strArr2, jVar, map, (Cursor) obj);
            }
        });
        if (strArr[0] == null) {
            return map;
        }
        o2.d dVarB = this.f19210a.B("SELECT overlay_mutation, largest_batch_id FROM document_overlays WHERE uid = ? AND collection_group = ? AND (collection_path > ? OR (collection_path = ? AND document_id > ?)) AND largest_batch_id = ?");
        String str2 = this.f19212c;
        String str3 = strArr[0];
        dVarB.b(str2, str, str3, str3, strArr2[0], Integer.valueOf(iArr[0])).e(new vv.k() { // from class: com.google.firebase.firestore.local.j1
            @Override // vv.k
            public final void accept(Object obj) {
                this.f19201a.j(jVar, map, (Cursor) obj);
            }
        });
        jVar.b();
        return map;
    }
}

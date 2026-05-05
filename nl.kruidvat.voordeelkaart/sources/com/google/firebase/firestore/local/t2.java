package com.google.firebase.firestore.local;

import android.database.Cursor;
import androidx.annotation.NonNull;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.local.o2;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import pv.p;

/* JADX INFO: compiled from: SQLiteRemoteDocumentCache.java */
/* JADX INFO: loaded from: classes4.dex */
final class t2 implements e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o2 f19352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m f19354c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f19355d = new c();

    /* JADX INFO: compiled from: SQLiteRemoteDocumentCache.java */
    private enum b {
        NO_DOCUMENT(1),
        FOUND_DOCUMENT(2),
        UNKNOWN_DOCUMENT(3),
        INVALID_DOCUMENT(4);

        final int dbValue;

        b(int i11) {
            this.dbValue = i11;
        }

        static b b(pv.r rVar) {
            if (rVar.e()) {
                return NO_DOCUMENT;
            }
            if (rVar.g()) {
                return FOUND_DOCUMENT;
            }
            if (rVar.f()) {
                return UNKNOWN_DOCUMENT;
            }
            vv.b.c(!rVar.o(), "MutableDocument has an unknown type", new Object[0]);
            return INVALID_DOCUMENT;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SQLiteRemoteDocumentCache.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ConcurrentHashMap<a, b> f19356a;

        /* JADX INFO: compiled from: SQLiteRemoteDocumentCache.java */
        private static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final String f19357a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final int f19358b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final int f19359c;

            a(String str, int i11, int i12) {
                this.f19357a = str;
                this.f19358b = i11;
                this.f19359c = i12;
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f19358b == aVar.f19358b && this.f19359c == aVar.f19359c && Objects.equals(this.f19357a, aVar.f19357a);
            }

            public int hashCode() {
                return Objects.hash(this.f19357a, Integer.valueOf(this.f19358b), Integer.valueOf(this.f19359c));
            }

            @NonNull
            public String toString() {
                return "DocumentTypeBackfiller.BackfillKey(path=" + this.f19357a + ", readTimeSeconds=" + this.f19358b + ", readTimeNanos=" + this.f19359c + ")";
            }
        }

        /* JADX INFO: compiled from: SQLiteRemoteDocumentCache.java */
        private static class b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final String f19360a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final Object[] f19361b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final int f19362c;

            b(String str, Object[] objArr, int i11) {
                this.f19360a = str;
                this.f19361b = objArr;
                this.f19362c = i11;
            }
        }

        private c() {
            this.f19356a = new ConcurrentHashMap<>();
        }

        void a(o2 o2Var) {
            while (true) {
                b bVarB = b();
                if (bVarB == null) {
                    return;
                } else {
                    o2Var.u(bVarB.f19360a, bVarB.f19361b);
                }
            }
        }

        b b() {
            if (this.f19356a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            StringBuilder sb3 = new StringBuilder();
            Iterator<a> it = this.f19356a.keySet().iterator();
            int i11 = 0;
            while (it.hasNext() && arrayList.size() < 900) {
                a next = it.next();
                b bVarRemove = this.f19356a.remove(next);
                if (bVarRemove != null) {
                    i11++;
                    arrayList.add(next.f19357a);
                    int size = arrayList.size();
                    arrayList.add(Integer.valueOf(next.f19358b));
                    int size2 = arrayList.size();
                    arrayList.add(Integer.valueOf(next.f19359c));
                    int size3 = arrayList.size();
                    arrayList.add(Integer.valueOf(bVarRemove.dbValue));
                    int size4 = arrayList.size();
                    sb2.append(" WHEN path=?");
                    sb2.append(size);
                    sb2.append(" AND read_time_seconds=?");
                    sb2.append(size2);
                    sb2.append(" AND read_time_nanos=?");
                    sb2.append(size3);
                    sb2.append(" THEN ?");
                    sb2.append(size4);
                    if (sb3.length() > 0) {
                        sb3.append(" OR");
                    }
                    sb3.append(" (path=?");
                    sb3.append(size);
                    sb3.append(" AND read_time_seconds=?");
                    sb3.append(size2);
                    sb3.append(" AND read_time_nanos=?");
                    sb3.append(size3);
                    sb3.append(')');
                }
            }
            if (i11 == 0) {
                return null;
            }
            return new b("UPDATE remote_documents SET document_type = CASE" + ((Object) sb2) + " ELSE NULL END WHERE" + ((Object) sb3), arrayList.toArray(), i11);
        }

        void c(String str, int i11, int i12, pv.r rVar) {
            this.f19356a.putIfAbsent(new a(str, i11, i12), b.b(rVar));
        }
    }

    t2(o2 o2Var, p pVar) {
        this.f19352a = o2Var;
        this.f19353b = pVar;
    }

    public static /* synthetic */ void f(t2 t2Var, byte[] bArr, int i11, int i12, boolean z11, String str, vv.p pVar, Map map) {
        pv.r rVarI = t2Var.i(bArr, i11, i12);
        if (z11) {
            t2Var.f19355d.c(str, i11, i12, rVarI);
        }
        if (pVar == null || ((Boolean) pVar.apply(rVarI)).booleanValue()) {
            synchronized (map) {
                map.put(rVarI.getKey(), rVarI);
            }
        }
    }

    private pv.r i(byte[] bArr, int i11, int i12) {
        try {
            return this.f19353b.c(tv.a.k0(bArr)).v(new pv.v(new Timestamp(i11, i12)));
        } catch (InvalidProtocolBufferException e11) {
            throw vv.b.a("MaybeDocument failed to parse: %s", e11);
        }
    }

    private Map<pv.k, pv.r> j(List<pv.t> list, p.a aVar, int i11, b bVar, final vv.p<pv.r, Boolean> pVar, z0 z0Var) {
        Timestamp timestampB = aVar.j().b();
        pv.k kVarH = aVar.h();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("SELECT contents, read_time_seconds, read_time_nanos, document_type, path FROM remote_documents WHERE path >= ? AND path < ? AND path_length = ? ");
        sb2.append(bVar == null ? "" : " AND (document_type IS NULL OR document_type = ?) ");
        sb2.append("AND (read_time_seconds > ? OR ( read_time_seconds = ? AND read_time_nanos > ?) OR ( read_time_seconds = ? AND read_time_nanos = ? and path > ?)) ");
        StringBuilder sbO = vv.a0.o(sb2.toString(), list.size(), " UNION ");
        sbO.append("ORDER BY read_time_seconds, read_time_nanos, path LIMIT ?");
        int i12 = 0;
        Object[] objArr = new Object[(((bVar != null ? 1 : 0) + 9) * list.size()) + 1];
        for (pv.t tVar : list) {
            String strC = f.c(tVar);
            objArr[i12] = strC;
            objArr[i12 + 1] = f.f(strC);
            int i13 = i12 + 3;
            objArr[i12 + 2] = Integer.valueOf(tVar.p() + 1);
            if (bVar != null) {
                objArr[i13] = Integer.valueOf(bVar.dbValue);
                i13 = i12 + 4;
            }
            objArr[i13] = Long.valueOf(timestampB.getSeconds());
            objArr[i13 + 1] = Long.valueOf(timestampB.getSeconds());
            objArr[i13 + 2] = Integer.valueOf(timestampB.getNanoseconds());
            objArr[i13 + 3] = Long.valueOf(timestampB.getSeconds());
            objArr[i13 + 4] = Integer.valueOf(timestampB.getNanoseconds());
            objArr[i13 + 5] = f.c(kVarH.n());
            i12 = i13 + 6;
        }
        objArr[i12] = Integer.valueOf(i11);
        final vv.j jVar = new vv.j();
        final HashMap map = new HashMap();
        this.f19352a.B(sbO.toString()).b(objArr).e(new vv.k() { // from class: com.google.firebase.firestore.local.s2
            @Override // vv.k
            public final void accept(Object obj) {
                this.f19327a.l(jVar, map, (Cursor) obj, pVar);
            }
        });
        jVar.b();
        this.f19355d.a(this.f19352a);
        synchronized (map) {
        }
        return map;
    }

    private Map<pv.k, pv.r> k(List<pv.t> list, p.a aVar, int i11, vv.p<pv.r, Boolean> pVar) {
        return j(list, aVar, i11, null, pVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(vv.j jVar, final Map<pv.k, pv.r> map, Cursor cursor, final vv.p<pv.r, Boolean> pVar) {
        final byte[] blob = cursor.getBlob(0);
        final int i11 = cursor.getInt(1);
        final int i12 = cursor.getInt(2);
        final boolean zIsNull = cursor.isNull(3);
        final String string = cursor.getString(4);
        Runnable runnable = new Runnable() { // from class: com.google.firebase.firestore.local.r2
            @Override // java.lang.Runnable
            public final void run() {
                t2.f(this.f19300a, blob, i11, i12, zIsNull, string, pVar, map);
            }
        };
        if (cursor.isFirst() && cursor.isLast()) {
            runnable.run();
        } else {
            jVar.c(runnable);
        }
    }

    @Override // com.google.firebase.firestore.local.e1
    public void a(pv.r rVar, pv.v vVar) {
        vv.b.c(!vVar.equals(pv.v.f61980b), "Cannot add document to the RemoteDocumentCache with a read time of zero", new Object[0]);
        pv.k key = rVar.getKey();
        Timestamp timestampB = vVar.b();
        this.f19352a.u("INSERT OR REPLACE INTO remote_documents (path, path_length, read_time_seconds, read_time_nanos, document_type, contents) VALUES (?, ?, ?, ?, ?, ?)", f.c(key.n()), Integer.valueOf(key.n().p()), Long.valueOf(timestampB.getSeconds()), Integer.valueOf(timestampB.getNanoseconds()), Integer.valueOf(b.b(rVar).dbValue), this.f19353b.j(rVar).toByteArray());
        this.f19354c.d(rVar.getKey().l());
    }

    @Override // com.google.firebase.firestore.local.e1
    public Map<pv.k, pv.r> b(String str, p.a aVar, int i11) {
        List<pv.t> listF = this.f19354c.f(str);
        ArrayList arrayList = new ArrayList(listF.size());
        Iterator<pv.t> it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().a(str));
        }
        if (arrayList.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        if (arrayList.size() * 9 < 900) {
            return k(arrayList, aVar, i11, null);
        }
        HashMap map = new HashMap();
        int i12 = 0;
        while (i12 < arrayList.size()) {
            int i13 = i12 + 100;
            map.putAll(k(arrayList.subList(i12, Math.min(arrayList.size(), i13)), aVar, i11, null));
            i12 = i13;
        }
        return vv.a0.n(map, i11, p.a.f61963b);
    }

    @Override // com.google.firebase.firestore.local.e1
    public Map<pv.k, pv.r> c(Iterable<pv.k> iterable) {
        final HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (pv.k kVar : iterable) {
            arrayList.add(f.c(kVar.n()));
            map.put(kVar, pv.r.q(kVar));
        }
        o2.b bVar = new o2.b(this.f19352a, "SELECT contents, read_time_seconds, read_time_nanos, document_type, path FROM remote_documents WHERE path IN (", arrayList, ") ORDER BY path");
        final vv.j jVar = new vv.j();
        while (bVar.d()) {
            bVar.e().e(new vv.k() { // from class: com.google.firebase.firestore.local.q2
                @Override // vv.k
                public final void accept(Object obj) {
                    this.f19293a.l(jVar, map, (Cursor) obj, null);
                }
            });
        }
        jVar.b();
        this.f19355d.a(this.f19352a);
        synchronized (map) {
        }
        return map;
    }

    @Override // com.google.firebase.firestore.local.e1
    public pv.r d(pv.k kVar) {
        return c(Collections.singletonList(kVar)).get(kVar);
    }

    @Override // com.google.firebase.firestore.local.e1
    public void e(m mVar) {
        this.f19354c = mVar;
    }

    @Override // com.google.firebase.firestore.local.e1
    public void removeAll(Collection<pv.k> collection) {
        if (collection.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        cv.c<pv.k, pv.h> cVarA = pv.i.a();
        for (pv.k kVar : collection) {
            arrayList.add(f.c(kVar.n()));
            cVarA = cVarA.f(kVar, pv.r.r(kVar, pv.v.f61980b));
        }
        o2.b bVar = new o2.b(this.f19352a, "DELETE FROM remote_documents WHERE path IN (", arrayList, ")");
        while (bVar.d()) {
            bVar.a();
        }
        this.f19354c.c(cVarA);
    }
}

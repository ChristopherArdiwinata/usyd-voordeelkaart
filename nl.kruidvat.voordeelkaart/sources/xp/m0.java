package xp;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.adyen.checkout.components.core.internal.data.model.StatusResponse;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import javax.inject.Singleton;
import pp.i;
import sp.a;
import sp.c;
import yp.a;

/* JADX INFO: compiled from: SQLiteEventStore.java */
/* JADX INFO: loaded from: classes4.dex */
@Singleton
public class m0 implements xp.d, yp.a, xp.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final np.c f87748f = np.c.b("proto");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v0 f87749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zp.a f87750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zp.a f87751c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f87752d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Provider<String> f87753e;

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface b<T, U> {
        U apply(T t11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SQLiteEventStore.java */
    static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f87754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f87755b;

        private c(String str, String str2) {
            this.f87754a = str;
            this.f87755b = str2;
        }
    }

    /* JADX INFO: compiled from: SQLiteEventStore.java */
    interface d<T> {
        T a();
    }

    @Inject
    m0(zp.a aVar, zp.a aVar2, e eVar, v0 v0Var, @Named("PACKAGE_NAME") Provider<String> provider) {
        this.f87749a = v0Var;
        this.f87750b = aVar;
        this.f87751c = aVar2;
        this.f87752d = eVar;
        this.f87753e = provider;
    }

    public static /* synthetic */ Object A(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.k(cursor.getInt(0), c.b.MAX_RETRIES_REACHED, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object A0(String str, c.b bVar, long j11, SQLiteDatabase sQLiteDatabase) {
        if (((Boolean) k2(sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())}), new b() { // from class: xp.y
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).getCount() > 0);
            }
        })).booleanValue()) {
            sQLiteDatabase.execSQL("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + " + j11 + " WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(bVar.getNumber())});
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("log_source", str);
        contentValues.put("reason", Integer.valueOf(bVar.getNumber()));
        contentValues.put("events_dropped_count", Long.valueOf(j11));
        sQLiteDatabase.insert("log_event_dropped", null, contentValues);
        return null;
    }

    public static /* synthetic */ Object C0(Map map, Cursor cursor) {
        while (true) {
            if (!cursor.moveToNext()) {
                return null;
            }
            long j11 = cursor.getLong(0);
            Set hashSet = (Set) map.get(Long.valueOf(j11));
            if (hashSet == null) {
                hashSet = new HashSet();
                map.put(Long.valueOf(j11), hashSet);
            }
            hashSet.add(new c(cursor.getString(1), cursor.getString(2)));
        }
    }

    public static /* synthetic */ Integer D0(final m0 m0Var, long j11, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        String[] strArr = {String.valueOf(j11)};
        k2(sQLiteDatabase.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr), new b() { // from class: xp.r
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.I(this.f87769a, (Cursor) obj);
            }
        });
        return Integer.valueOf(sQLiteDatabase.delete("events", "timestamp_ms < ?", strArr));
    }

    public static /* synthetic */ SQLiteDatabase E(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to open db.", th2);
    }

    public static /* synthetic */ Object I(m0 m0Var, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            m0Var.k(cursor.getInt(0), c.b.MESSAGE_TOO_OLD, cursor.getString(1));
        }
        return null;
    }

    public static /* synthetic */ Object P0(m0 m0Var, List list, pp.p pVar, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            long j11 = cursor.getLong(0);
            boolean z11 = cursor.getInt(7) != 0;
            i.a aVarO = pp.i.a().n(cursor.getString(1)).i(cursor.getLong(2)).o(cursor.getLong(3));
            if (z11) {
                aVarO.h(new pp.h(i2(cursor.getString(4)), cursor.getBlob(5)));
            } else {
                aVarO.h(new pp.h(i2(cursor.getString(4)), m0Var.g2(j11)));
            }
            if (!cursor.isNull(6)) {
                aVarO.g(Integer.valueOf(cursor.getInt(6)));
            }
            if (!cursor.isNull(8)) {
                aVarO.l(Integer.valueOf(cursor.getInt(8)));
            }
            if (!cursor.isNull(9)) {
                aVarO.m(cursor.getString(9));
            }
            if (!cursor.isNull(10)) {
                aVarO.j(cursor.getBlob(10));
            }
            if (!cursor.isNull(11)) {
                aVarO.k(cursor.getBlob(11));
            }
            list.add(k.a(j11, pVar, aVarO.d()));
        }
        return null;
    }

    private long R1(SQLiteDatabase sQLiteDatabase, pp.p pVar) {
        Long lY1 = Y1(sQLiteDatabase, pVar);
        if (lY1 != null) {
            return lY1.longValue();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("backend_name", pVar.b());
        contentValues.put("priority", Integer.valueOf(aq.a.a(pVar.d())));
        contentValues.put("next_request_ms", (Integer) 0);
        if (pVar.c() != null) {
            contentValues.put("extras", Base64.encodeToString(pVar.c(), 0));
        }
        return sQLiteDatabase.insert("transport_contexts", null, contentValues);
    }

    public static /* synthetic */ Object S(final m0 m0Var, String str, String str2, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement(str).execute();
        k2(sQLiteDatabase.rawQuery(str2, null), new b() { // from class: xp.u
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.A(this.f87774a, (Cursor) obj);
            }
        });
        sQLiteDatabase.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
        return null;
    }

    public static /* synthetic */ Object T0(m0 m0Var, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        sQLiteDatabase.compileStatement("DELETE FROM log_event_dropped").execute();
        sQLiteDatabase.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + m0Var.f87750b.a()).execute();
        return null;
    }

    private sp.b U1() {
        return sp.b.b().b(sp.e.c().b(S1()).c(e.f87731a.f()).a()).a();
    }

    private long V1() {
        return T1().compileStatement("PRAGMA page_count").simpleQueryForLong();
    }

    public static /* synthetic */ sp.a W0(final m0 m0Var, String str, final Map map, final a.C1057a c1057a, SQLiteDatabase sQLiteDatabase) {
        m0Var.getClass();
        return (sp.a) k2(sQLiteDatabase.rawQuery(str, new String[0]), new b() { // from class: xp.a0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.i0(this.f87723a, map, c1057a, (Cursor) obj);
            }
        });
    }

    private long W1() {
        return T1().compileStatement("PRAGMA page_size").simpleQueryForLong();
    }

    public static /* synthetic */ Long X0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return 0L;
    }

    private sp.f X1() {
        final long jA = this.f87750b.a();
        return (sp.f) Z1(new b() { // from class: xp.c0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.b1(jA, (SQLiteDatabase) obj);
            }
        });
    }

    private Long Y1(SQLiteDatabase sQLiteDatabase, pp.p pVar) {
        StringBuilder sb2 = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pVar.b(), String.valueOf(aq.a.a(pVar.d()))));
        if (pVar.c() != null) {
            sb2.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(pVar.c(), 0));
        } else {
            sb2.append(" and extras is null");
        }
        return (Long) k2(sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb2.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null), new b() { // from class: xp.x
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.r0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ Boolean a0(m0 m0Var, pp.p pVar, SQLiteDatabase sQLiteDatabase) {
        Long lY1 = m0Var.Y1(sQLiteDatabase, pVar);
        return lY1 == null ? Boolean.FALSE : (Boolean) k2(m0Var.T1().rawQuery("SELECT 1 FROM events WHERE context_id = ? LIMIT 1", new String[]{lY1.toString()}), new b() { // from class: xp.t
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return Boolean.valueOf(((Cursor) obj).moveToNext());
            }
        });
    }

    private boolean a2() {
        return V1() * W1() >= this.f87752d.f();
    }

    public static /* synthetic */ Object b0(long j11, pp.p pVar, SQLiteDatabase sQLiteDatabase) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(j11));
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(aq.a.a(pVar.d()))}) < 1) {
            contentValues.put("backend_name", pVar.b());
            contentValues.put("priority", Integer.valueOf(aq.a.a(pVar.d())));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    public static /* synthetic */ sp.f b1(final long j11, SQLiteDatabase sQLiteDatabase) {
        return (sp.f) k2(sQLiteDatabase.rawQuery("SELECT last_metrics_upload_ms FROM global_log_event_state LIMIT 1", new String[0]), new b() { // from class: xp.d0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.s(j11, (Cursor) obj);
            }
        });
    }

    private List<k> b2(List<k> list, Map<Long, Set<c>> map) {
        ListIterator<k> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            k next = listIterator.next();
            if (map.containsKey(Long.valueOf(next.c()))) {
                i.a aVarP = next.b().p();
                for (c cVar : map.get(Long.valueOf(next.c()))) {
                    aVarP.c(cVar.f87754a, cVar.f87755b);
                }
                listIterator.set(k.a(next.c(), next.d(), aVarP.d()));
            }
        }
        return list;
    }

    private c.b c1(int i11) {
        c.b bVar = c.b.REASON_UNKNOWN;
        if (i11 == bVar.getNumber()) {
            return bVar;
        }
        c.b bVar2 = c.b.MESSAGE_TOO_OLD;
        if (i11 == bVar2.getNumber()) {
            return bVar2;
        }
        c.b bVar3 = c.b.CACHE_FULL;
        if (i11 == bVar3.getNumber()) {
            return bVar3;
        }
        c.b bVar4 = c.b.PAYLOAD_TOO_BIG;
        if (i11 == bVar4.getNumber()) {
            return bVar4;
        }
        c.b bVar5 = c.b.MAX_RETRIES_REACHED;
        if (i11 == bVar5.getNumber()) {
            return bVar5;
        }
        c.b bVar6 = c.b.INVALID_PAYLOD;
        if (i11 == bVar6.getNumber()) {
            return bVar6;
        }
        c.b bVar7 = c.b.SERVER_ERROR;
        if (i11 == bVar7.getNumber()) {
            return bVar7;
        }
        tp.a.b("SQLiteEventStore", "%n is not valid. No matched LogEventDropped-Reason found. Treated it as REASON_UNKNOWN", Integer.valueOf(i11));
        return bVar;
    }

    private List<k> c2(SQLiteDatabase sQLiteDatabase, final pp.p pVar, int i11) {
        final ArrayList arrayList = new ArrayList();
        Long lY1 = Y1(sQLiteDatabase, pVar);
        if (lY1 == null) {
            return arrayList;
        }
        k2(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", StatusResponse.PAYLOAD, "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{lY1.toString()}, null, null, null, String.valueOf(i11)), new b() { // from class: xp.v
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.P0(this.f87775a, arrayList, pVar, (Cursor) obj);
            }
        });
        return arrayList;
    }

    public static /* synthetic */ byte[] d0(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        int length = 0;
        while (cursor.moveToNext()) {
            byte[] blob = cursor.getBlob(0);
            arrayList.add(blob);
            length += blob.length;
        }
        byte[] bArr = new byte[length];
        int length2 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            byte[] bArr2 = (byte[]) arrayList.get(i11);
            System.arraycopy(bArr2, 0, bArr, length2, bArr2.length);
            length2 += bArr2.length;
        }
        return bArr;
    }

    private void d1(final SQLiteDatabase sQLiteDatabase) {
        h2(new d() { // from class: xp.l
            @Override // xp.m0.d
            public final Object a() {
                return m0.p0(sQLiteDatabase);
            }
        }, new b() { // from class: xp.w
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.v0((Throwable) obj);
            }
        });
    }

    private Map<Long, Set<c>> d2(SQLiteDatabase sQLiteDatabase, List<k> list) {
        final HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder("event_id IN (");
        for (int i11 = 0; i11 < list.size(); i11++) {
            sb2.append(list.get(i11).c());
            if (i11 < list.size() - 1) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        k2(sQLiteDatabase.query("event_metadata", new String[]{"event_id", "name", "value"}, sb2.toString(), null, null, null, null), new b() { // from class: xp.z
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.C0(map, (Cursor) obj);
            }
        });
        return map;
    }

    private static byte[] e2(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 0);
    }

    private void f2(a.C1057a c1057a, Map<String, List<sp.c>> map) {
        for (Map.Entry<String, List<sp.c>> entry : map.entrySet()) {
            c1057a.a(sp.d.c().c(entry.getKey()).b(entry.getValue()).a());
        }
    }

    private byte[] g2(long j11) {
        return (byte[]) k2(T1().query("event_payloads", new String[]{"bytes"}, "event_id = ?", new String[]{String.valueOf(j11)}, null, null, "sequence_num"), new b() { // from class: xp.b0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.d0((Cursor) obj);
            }
        });
    }

    public static /* synthetic */ List h0(SQLiteDatabase sQLiteDatabase) {
        return (List) k2(sQLiteDatabase.rawQuery("SELECT distinct t._id, t.backend_name, t.priority, t.extras FROM transport_contexts AS t, events AS e WHERE e.context_id = t._id", new String[0]), new b() { // from class: xp.j0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.z((Cursor) obj);
            }
        });
    }

    private <T> T h2(d<T> dVar, b<Throwable, T> bVar) {
        long jA = this.f87751c.a();
        while (true) {
            try {
                return dVar.a();
            } catch (SQLiteDatabaseLockedException e11) {
                if (this.f87751c.a() >= ((long) this.f87752d.b()) + jA) {
                    return bVar.apply(e11);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public static /* synthetic */ sp.a i0(m0 m0Var, Map map, a.C1057a c1057a, Cursor cursor) {
        m0Var.getClass();
        while (cursor.moveToNext()) {
            String string = cursor.getString(0);
            c.b bVarC1 = m0Var.c1(cursor.getInt(1));
            long j11 = cursor.getLong(2);
            if (!map.containsKey(string)) {
                map.put(string, new ArrayList());
            }
            ((List) map.get(string)).add(sp.c.c().c(bVarC1).b(j11).a());
        }
        m0Var.f2(c1057a, map);
        return c1057a.e(m0Var.X1()).d(m0Var.U1()).c(m0Var.f87753e.get()).b();
    }

    private static np.c i2(String str) {
        return str == null ? f87748f : np.c.b(str);
    }

    private static String j2(Iterable<k> iterable) {
        StringBuilder sb2 = new StringBuilder("(");
        Iterator<k> it = iterable.iterator();
        while (it.hasNext()) {
            sb2.append(it.next().c());
            if (it.hasNext()) {
                sb2.append(',');
            }
        }
        sb2.append(')');
        return sb2.toString();
    }

    static <T> T k2(Cursor cursor, b<Cursor, T> bVar) {
        try {
            return bVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public static /* synthetic */ Long o0(m0 m0Var, pp.i iVar, pp.p pVar, SQLiteDatabase sQLiteDatabase) {
        if (m0Var.a2()) {
            m0Var.k(1L, c.b.CACHE_FULL, iVar.n());
            return -1L;
        }
        long jR1 = m0Var.R1(sQLiteDatabase, pVar);
        int iE = m0Var.f87752d.e();
        byte[] bArrA = iVar.e().a();
        boolean z11 = bArrA.length <= iE;
        ContentValues contentValues = new ContentValues();
        contentValues.put("context_id", Long.valueOf(jR1));
        contentValues.put("transport_name", iVar.n());
        contentValues.put("timestamp_ms", Long.valueOf(iVar.f()));
        contentValues.put("uptime_ms", Long.valueOf(iVar.o()));
        contentValues.put("payload_encoding", iVar.e().b().a());
        contentValues.put("code", iVar.d());
        contentValues.put("num_attempts", (Integer) 0);
        contentValues.put("inline", Boolean.valueOf(z11));
        contentValues.put(StatusResponse.PAYLOAD, z11 ? bArrA : new byte[0]);
        contentValues.put("product_id", iVar.l());
        contentValues.put("pseudonymous_id", iVar.m());
        contentValues.put("experiment_ids_clear_blob", iVar.g());
        contentValues.put("experiment_ids_encrypted_blob", iVar.h());
        long jInsert = sQLiteDatabase.insert("events", null, contentValues);
        if (!z11) {
            int iCeil = (int) Math.ceil(((double) bArrA.length) / ((double) iE));
            for (int i11 = 1; i11 <= iCeil; i11++) {
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrA, (i11 - 1) * iE, Math.min(i11 * iE, bArrA.length));
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("event_id", Long.valueOf(jInsert));
                contentValues2.put("sequence_num", Integer.valueOf(i11));
                contentValues2.put("bytes", bArrCopyOfRange);
                sQLiteDatabase.insert("event_payloads", null, contentValues2);
            }
        }
        for (Map.Entry<String, String> entry : iVar.k().entrySet()) {
            ContentValues contentValues3 = new ContentValues();
            contentValues3.put("event_id", Long.valueOf(jInsert));
            contentValues3.put("name", entry.getKey());
            contentValues3.put("value", entry.getValue());
            sQLiteDatabase.insert("event_metadata", null, contentValues3);
        }
        return Long.valueOf(jInsert);
    }

    public static /* synthetic */ Object p0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.beginTransaction();
        return null;
    }

    public static /* synthetic */ Long r0(Cursor cursor) {
        if (cursor.moveToNext()) {
            return Long.valueOf(cursor.getLong(0));
        }
        return null;
    }

    public static /* synthetic */ sp.f s(long j11, Cursor cursor) {
        cursor.moveToNext();
        return sp.f.c().c(cursor.getLong(0)).b(j11).a();
    }

    public static /* synthetic */ List u(m0 m0Var, pp.p pVar, SQLiteDatabase sQLiteDatabase) {
        List<k> listC2 = m0Var.c2(sQLiteDatabase, pVar, m0Var.f87752d.d());
        for (np.f fVar : np.f.values()) {
            if (fVar != pVar.d()) {
                int iD = m0Var.f87752d.d() - listC2.size();
                if (iD <= 0) {
                    break;
                }
                listC2.addAll(m0Var.c2(sQLiteDatabase, pVar.f(fVar), iD));
            }
        }
        return m0Var.b2(listC2, m0Var.d2(sQLiteDatabase, listC2));
    }

    public static /* synthetic */ Object v0(Throwable th2) {
        throw new SynchronizationException("Timed out while trying to acquire the lock.", th2);
    }

    public static /* synthetic */ List z(Cursor cursor) {
        ArrayList arrayList = new ArrayList();
        while (cursor.moveToNext()) {
            arrayList.add(pp.p.a().b(cursor.getString(1)).d(aq.a.b(cursor.getInt(2))).c(e2(cursor.getString(3))).a());
        }
        return arrayList;
    }

    @Override // xp.d
    public Iterable<k> A1(final pp.p pVar) {
        return (Iterable) Z1(new b() { // from class: xp.l0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.u(this.f87743a, pVar, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // xp.d
    public int C() {
        final long jA = this.f87750b.a() - this.f87752d.c();
        return ((Integer) Z1(new b() { // from class: xp.i0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.D0(this.f87736a, jA, (SQLiteDatabase) obj);
            }
        })).intValue();
    }

    @Override // xp.d
    public void D(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            T1().compileStatement("DELETE FROM events WHERE _id in " + j2(iterable)).execute();
        }
    }

    @Override // xp.d
    public k E1(final pp.p pVar, final pp.i iVar) {
        tp.a.c("SQLiteEventStore", "Storing event with priority=%s, name=%s for destination %s", pVar.d(), iVar.n(), pVar.b());
        long jLongValue = ((Long) Z1(new b() { // from class: xp.m
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.o0(this.f87745a, iVar, pVar, (SQLiteDatabase) obj);
            }
        })).longValue();
        if (jLongValue < 1) {
            return null;
        }
        return k.a(jLongValue, pVar, iVar);
    }

    @Override // xp.d
    public void I0(Iterable<k> iterable) {
        if (iterable.iterator().hasNext()) {
            final String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + j2(iterable);
            final String str2 = "SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name";
            Z1(new b() { // from class: xp.k0
                @Override // xp.m0.b
                public final Object apply(Object obj) {
                    return m0.S(this.f87739a, str, str2, (SQLiteDatabase) obj);
                }
            });
        }
    }

    @Override // xp.d
    public long J1(pp.p pVar) {
        return ((Long) k2(T1().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{pVar.b(), String.valueOf(aq.a.a(pVar.d()))}), new b() { // from class: xp.h0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.X0((Cursor) obj);
            }
        })).longValue();
    }

    @Override // xp.d
    public boolean M1(final pp.p pVar) {
        return ((Boolean) Z1(new b() { // from class: xp.n
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.a0(this.f87756a, pVar, (SQLiteDatabase) obj);
            }
        })).booleanValue();
    }

    @Override // xp.d
    public Iterable<pp.p> R() {
        return (Iterable) Z1(new b() { // from class: xp.g0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.h0((SQLiteDatabase) obj);
            }
        });
    }

    long S1() {
        return V1() * W1();
    }

    SQLiteDatabase T1() {
        final v0 v0Var = this.f87749a;
        Objects.requireNonNull(v0Var);
        return (SQLiteDatabase) h2(new d() { // from class: xp.e0
            @Override // xp.m0.d
            public final Object a() {
                return v0Var.getWritableDatabase();
            }
        }, new b() { // from class: xp.f0
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.E((Throwable) obj);
            }
        });
    }

    <T> T Z1(b<SQLiteDatabase, T> bVar) {
        SQLiteDatabase sQLiteDatabaseT1 = T1();
        sQLiteDatabaseT1.beginTransaction();
        try {
            T tApply = bVar.apply(sQLiteDatabaseT1);
            sQLiteDatabaseT1.setTransactionSuccessful();
            return tApply;
        } finally {
            sQLiteDatabaseT1.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f87749a.close();
    }

    @Override // xp.c
    public void e() {
        Z1(new b() { // from class: xp.p
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.T0(this.f87765a, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // yp.a
    public <T> T f(a.InterfaceC1332a<T> interfaceC1332a) {
        SQLiteDatabase sQLiteDatabaseT1 = T1();
        d1(sQLiteDatabaseT1);
        try {
            T tH = interfaceC1332a.h();
            sQLiteDatabaseT1.setTransactionSuccessful();
            return tH;
        } finally {
            sQLiteDatabaseT1.endTransaction();
        }
    }

    @Override // xp.c
    public sp.a g() {
        final a.C1057a c1057aE = sp.a.e();
        final HashMap map = new HashMap();
        final String str = "SELECT log_source, reason, events_dropped_count FROM log_event_dropped";
        return (sp.a) Z1(new b() { // from class: xp.s
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.W0(this.f87770a, str, map, c1057aE, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // xp.c
    public void k(final long j11, final c.b bVar, final String str) {
        Z1(new b() { // from class: xp.q
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.A0(str, bVar, j11, (SQLiteDatabase) obj);
            }
        });
    }

    @Override // xp.d
    public void t1(final pp.p pVar, final long j11) {
        Z1(new b() { // from class: xp.o
            @Override // xp.m0.b
            public final Object apply(Object obj) {
                return m0.b0(j11, pVar, (SQLiteDatabase) obj);
            }
        });
    }
}

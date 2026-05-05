package aa;

import aa.q;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.a1;
import kotlin.collections.r0;
import kotlin.collections.u;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: SchemaInfoUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00160\u00152\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u000e\u001a)\u0010\u001e\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\"\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00000 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!¨\u0006#"}, d2 = {"", "type", "", "a", "(Ljava/lang/String;)I", "Lfa/b;", "connection", "tableName", "Laa/q;", "g", "(Lfa/b;Ljava/lang/String;)Laa/q;", "", "Laa/q$c;", "d", "(Lfa/b;Ljava/lang/String;)Ljava/util/Set;", "Lfa/d;", "stmt", "", "Laa/e;", "c", "(Lfa/d;)Ljava/util/List;", "", "Laa/q$a;", "b", "(Lfa/b;Ljava/lang/String;)Ljava/util/Map;", "Laa/q$d;", "f", "name", "", "unique", "e", "(Lfa/b;Ljava/lang/String;Z)Laa/q$d;", "", "[Ljava/lang/String;", "FTS_OPTIONS", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f1264a = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e((Integer) ((Map.Entry) t11).getKey(), (Integer) ((Map.Entry) t12).getKey());
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e((Integer) ((Map.Entry) t11).getKey(), (Integer) ((Map.Entry) t12).getKey());
        }
    }

    public static final int a(String str) {
        if (str == null) {
            return 5;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        s.h(upperCase, "toUpperCase(...)");
        if (x60.r.b0(upperCase, "INT", false, 2, null)) {
            return 3;
        }
        if (x60.r.b0(upperCase, "CHAR", false, 2, null) || x60.r.b0(upperCase, "CLOB", false, 2, null) || x60.r.b0(upperCase, "TEXT", false, 2, null)) {
            return 2;
        }
        if (x60.r.b0(upperCase, "BLOB", false, 2, null)) {
            return 5;
        }
        return (x60.r.b0(upperCase, "REAL", false, 2, null) || x60.r.b0(upperCase, "FLOA", false, 2, null) || x60.r.b0(upperCase, "DOUB", false, 2, null)) ? 4 : 1;
    }

    private static final Map<String, q.a> b(fa.b bVar, String str) throws Exception {
        fa.d dVarP1 = bVar.P1("PRAGMA table_info(`" + str + "`)");
        try {
            if (!dVarP1.K1()) {
                Map<String, q.a> mapI = r0.i();
                x30.a.a(dVarP1, null);
                return mapI;
            }
            int iA = l.a(dVarP1, "name");
            int iA2 = l.a(dVarP1, "type");
            int iA3 = l.a(dVarP1, "notnull");
            int iA4 = l.a(dVarP1, "pk");
            int iA5 = l.a(dVarP1, "dflt_value");
            Map mapC = r0.c();
            do {
                String strS1 = dVarP1.s1(iA);
                mapC.put(strS1, new q.a(strS1, dVarP1.s1(iA2), dVarP1.getLong(iA3) != 0, (int) dVarP1.getLong(iA4), dVarP1.isNull(iA5) ? null : dVarP1.s1(iA5), 2));
            } while (dVarP1.K1());
            Map<String, q.a> mapB = r0.b(mapC);
            x30.a.a(dVarP1, null);
            return mapB;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                x30.a.a(dVarP1, th2);
                throw th3;
            }
        }
    }

    private static final List<e> c(fa.d dVar) {
        int iA = l.a(dVar, "id");
        int iA2 = l.a(dVar, "seq");
        int iA3 = l.a(dVar, "from");
        int iA4 = l.a(dVar, "to");
        List listC = u.c();
        while (dVar.K1()) {
            listC.add(new e((int) dVar.getLong(iA), (int) dVar.getLong(iA2), dVar.s1(iA3), dVar.s1(iA4)));
        }
        return u.X0(u.a(listC));
    }

    private static final Set<q.c> d(fa.b bVar, String str) throws Exception {
        fa.d dVarP1 = bVar.P1("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int iA = l.a(dVarP1, "id");
            int iA2 = l.a(dVarP1, "seq");
            int iA3 = l.a(dVarP1, "table");
            int iA4 = l.a(dVarP1, "on_delete");
            int iA5 = l.a(dVarP1, "on_update");
            List<e> listC = c(dVarP1);
            dVarP1.reset();
            Set setB = a1.b();
            while (dVarP1.K1()) {
                if (dVarP1.getLong(iA2) == 0) {
                    int i11 = (int) dVarP1.getLong(iA);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<e> arrayList3 = new ArrayList();
                    for (Object obj : listC) {
                        if (((e) obj).getId() == i11) {
                            arrayList3.add(obj);
                        }
                    }
                    for (e eVar : arrayList3) {
                        arrayList.add(eVar.getFrom());
                        arrayList2.add(eVar.getTo());
                    }
                    setB.add(new q.c(dVarP1.s1(iA3), dVarP1.s1(iA4), dVarP1.s1(iA5), arrayList, arrayList2));
                }
            }
            Set<q.c> setA = a1.a(setB);
            x30.a.a(dVarP1, null);
            return setA;
        } finally {
        }
    }

    private static final q.d e(fa.b bVar, String str, boolean z11) throws Exception {
        fa.d dVarP1 = bVar.P1("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int iA = l.a(dVarP1, "seqno");
            int iA2 = l.a(dVarP1, "cid");
            int iA3 = l.a(dVarP1, "name");
            int iA4 = l.a(dVarP1, "desc");
            if (iA != -1 && iA2 != -1 && iA3 != -1 && iA4 != -1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                while (dVarP1.K1()) {
                    if (((int) dVarP1.getLong(iA2)) >= 0) {
                        int i11 = (int) dVarP1.getLong(iA);
                        String strS1 = dVarP1.s1(iA3);
                        String str2 = dVarP1.getLong(iA4) > 0 ? "DESC" : "ASC";
                        linkedHashMap.put(Integer.valueOf(i11), strS1);
                        linkedHashMap2.put(Integer.valueOf(i11), str2);
                    }
                }
                List listY0 = u.Y0(linkedHashMap.entrySet(), new a());
                ArrayList arrayList = new ArrayList(u.y(listY0, 10));
                Iterator it = listY0.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Map.Entry) it.next()).getValue());
                }
                List listK1 = u.k1(arrayList);
                List listY02 = u.Y0(linkedHashMap2.entrySet(), new b());
                ArrayList arrayList2 = new ArrayList(u.y(listY02, 10));
                Iterator it2 = listY02.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((String) ((Map.Entry) it2.next()).getValue());
                }
                q.d dVar = new q.d(str, z11, listK1, u.k1(arrayList2));
                x30.a.a(dVarP1, null);
                return dVar;
            }
            x30.a.a(dVarP1, null);
            return null;
        } finally {
        }
    }

    private static final Set<q.d> f(fa.b bVar, String str) throws Exception {
        fa.d dVarP1 = bVar.P1("PRAGMA index_list(`" + str + "`)");
        try {
            int iA = l.a(dVarP1, "name");
            int iA2 = l.a(dVarP1, "origin");
            int iA3 = l.a(dVarP1, "unique");
            if (iA != -1 && iA2 != -1 && iA3 != -1) {
                Set setB = a1.b();
                while (dVarP1.K1()) {
                    if (s.e("c", dVarP1.s1(iA2))) {
                        q.d dVarE = e(bVar, dVarP1.s1(iA), dVarP1.getLong(iA3) == 1);
                        if (dVarE == null) {
                            x30.a.a(dVarP1, null);
                            return null;
                        }
                        setB.add(dVarE);
                    }
                }
                Set<q.d> setA = a1.a(setB);
                x30.a.a(dVarP1, null);
                return setA;
            }
            x30.a.a(dVarP1, null);
            return null;
        } finally {
        }
    }

    public static final q g(fa.b connection, String tableName) {
        s.i(connection, "connection");
        s.i(tableName, "tableName");
        return new q(tableName, b(connection, tableName), d(connection, tableName), f(connection, tableName));
    }
}

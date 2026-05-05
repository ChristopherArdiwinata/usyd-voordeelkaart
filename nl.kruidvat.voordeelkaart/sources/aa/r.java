package aa;

import aa.q;
import com.adyen.threeds2.R;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import l30.j0;

/* JADX INFO: compiled from: TableInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001d\u0010\r\u001a\u00020\u0003*\u00020\f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\t2\b\u0010\u0002\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0006*\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\t*\u00020\fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0019\u001a\u00020\u0003*\u00020\u00182\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\t*\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010 \u001a\u00020\u0003*\u00020\u001f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010\"\u001a\u00020\u0006*\u00020\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010$\u001a\u00020\t*\u00020\u001fH\u0000¢\u0006\u0004\b$\u0010%\u001a\u001b\u0010(\u001a\u00020\t2\n\u0010'\u001a\u0006\u0012\u0002\b\u00030&H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0017\u0010+\u001a\u00020**\u0006\u0012\u0002\b\u00030&H\u0002¢\u0006\u0004\b+\u0010,\u001a\u0017\u0010-\u001a\u00020**\u0006\u0012\u0002\b\u00030&H\u0002¢\u0006\u0004\b-\u0010,¨\u0006."}, d2 = {"Laa/q;", "", "other", "", "f", "(Laa/q;Ljava/lang/Object;)Z", "", "k", "(Laa/q;)I", "", "q", "(Laa/q;)Ljava/lang/String;", "Laa/q$a;", "c", "(Laa/q$a;Ljava/lang/Object;)Z", "current", "b", "(Ljava/lang/String;Ljava/lang/String;)Z", "a", "(Ljava/lang/String;)Z", "h", "(Laa/q$a;)I", "n", "(Laa/q$a;)Ljava/lang/String;", "Laa/q$c;", "d", "(Laa/q$c;Ljava/lang/Object;)Z", "i", "(Laa/q$c;)I", "o", "(Laa/q$c;)Ljava/lang/String;", "Laa/q$d;", "e", "(Laa/q$d;Ljava/lang/Object;)Z", "j", "(Laa/q$d;)I", "p", "(Laa/q$d;)Ljava/lang/String;", "", "collection", "g", "(Ljava/util/Collection;)Ljava/lang/String;", "Ll30/j0;", "m", "(Ljava/util/Collection;)V", "l", "room-runtime_release"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class r {

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((q.a) t11).name, ((q.a) t12).name);
        }
    }

    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t11, T t12) {
            return o30.a.e(((q.d) t11).name, ((q.d) t12).name);
        }
    }

    private static final boolean a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            int i14 = i13 + 1;
            if (i13 == 0 && cCharAt != '(') {
                return false;
            }
            if (cCharAt == '(') {
                i12++;
            } else if (cCharAt == ')' && i12 - 1 == 0 && i13 != str.length() - 1) {
                return false;
            }
            i11++;
            i13 = i14;
        }
        return i12 == 0;
    }

    public static final boolean b(String current, String str) {
        s.i(current, "current");
        if (s.e(current, str)) {
            return true;
        }
        if (!a(current)) {
            return false;
        }
        String strSubstring = current.substring(1, current.length() - 1);
        s.h(strSubstring, "substring(...)");
        return s.e(x60.r.m1(strSubstring).toString(), str);
    }

    public static final boolean c(q.a aVar, Object obj) {
        s.i(aVar, "<this>");
        if (aVar == obj) {
            return true;
        }
        if (!(obj instanceof q.a)) {
            return false;
        }
        q.a aVar2 = (q.a) obj;
        if (aVar.a() != aVar2.a() || !s.e(aVar.name, aVar2.name) || aVar.notNull != aVar2.notNull) {
            return false;
        }
        String str = aVar.defaultValue;
        String str2 = aVar2.defaultValue;
        if (aVar.createdFrom == 1 && aVar2.createdFrom == 2 && str != null && !b(str, str2)) {
            return false;
        }
        if (aVar.createdFrom == 2 && aVar2.createdFrom == 1 && str2 != null && !b(str2, str)) {
            return false;
        }
        int i11 = aVar.createdFrom;
        return (i11 == 0 || i11 != aVar2.createdFrom || (str == null ? str2 == null : b(str, str2))) && aVar.affinity == aVar2.affinity;
    }

    public static final boolean d(q.c cVar, Object obj) {
        s.i(cVar, "<this>");
        if (cVar == obj) {
            return true;
        }
        if (!(obj instanceof q.c)) {
            return false;
        }
        q.c cVar2 = (q.c) obj;
        if (s.e(cVar.referenceTable, cVar2.referenceTable) && s.e(cVar.onDelete, cVar2.onDelete) && s.e(cVar.onUpdate, cVar2.onUpdate) && s.e(cVar.columnNames, cVar2.columnNames)) {
            return s.e(cVar.referenceColumnNames, cVar2.referenceColumnNames);
        }
        return false;
    }

    public static final boolean e(q.d dVar, Object obj) {
        s.i(dVar, "<this>");
        if (dVar == obj) {
            return true;
        }
        if (!(obj instanceof q.d)) {
            return false;
        }
        q.d dVar2 = (q.d) obj;
        if (dVar.unique == dVar2.unique && s.e(dVar.columns, dVar2.columns) && s.e(dVar.orders, dVar2.orders)) {
            return x60.r.V(dVar.name, "index_", false, 2, null) ? x60.r.V(dVar2.name, "index_", false, 2, null) : s.e(dVar.name, dVar2.name);
        }
        return false;
    }

    public static final boolean f(q qVar, Object obj) {
        Set<q.d> set;
        s.i(qVar, "<this>");
        if (qVar == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar2 = (q) obj;
        if (!s.e(qVar.name, qVar2.name) || !s.e(qVar.columns, qVar2.columns) || !s.e(qVar.foreignKeys, qVar2.foreignKeys)) {
            return false;
        }
        Set<q.d> set2 = qVar.indices;
        if (set2 == null || (set = qVar2.indices) == null) {
            return true;
        }
        return s.e(set2, set);
    }

    public static final String g(Collection<?> collection) {
        s.i(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return x60.r.j(u.C0(collection, ",\n", "\n", "\n", 0, null, null, 56, null), null, 1, null) + "},";
    }

    public static final int h(q.a aVar) {
        s.i(aVar, "<this>");
        return (((((aVar.name.hashCode() * 31) + aVar.affinity) * 31) + (aVar.notNull ? 1231 : 1237)) * 31) + aVar.primaryKeyPosition;
    }

    public static final int i(q.c cVar) {
        s.i(cVar, "<this>");
        return (((((((cVar.referenceTable.hashCode() * 31) + cVar.onDelete.hashCode()) * 31) + cVar.onUpdate.hashCode()) * 31) + cVar.columnNames.hashCode()) * 31) + cVar.referenceColumnNames.hashCode();
    }

    public static final int j(q.d dVar) {
        s.i(dVar, "<this>");
        return ((((((x60.r.V(dVar.name, "index_", false, 2, null) ? -1184239155 : dVar.name.hashCode()) * 31) + (dVar.unique ? 1 : 0)) * 31) + dVar.columns.hashCode()) * 31) + dVar.orders.hashCode();
    }

    public static final int k(q qVar) {
        s.i(qVar, "<this>");
        return (((qVar.name.hashCode() * 31) + qVar.columns.hashCode()) * 31) + qVar.foreignKeys.hashCode();
    }

    private static final void l(Collection<?> collection) {
        x60.r.j(u.C0(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        x60.r.j(" }", null, 1, null);
    }

    private static final void m(Collection<?> collection) {
        x60.r.j(u.C0(collection, ",", null, null, 0, null, null, 62, null), null, 1, null);
        x60.r.j("},", null, 1, null);
    }

    public static final String n(q.a aVar) {
        s.i(aVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Column {\n            |   name = '");
        sb2.append(aVar.name);
        sb2.append("',\n            |   type = '");
        sb2.append(aVar.type);
        sb2.append("',\n            |   affinity = '");
        sb2.append(aVar.affinity);
        sb2.append("',\n            |   notNull = '");
        sb2.append(aVar.notNull);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(aVar.primaryKeyPosition);
        sb2.append("',\n            |   defaultValue = '");
        String str = aVar.defaultValue;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return x60.r.j(x60.r.p(sb2.toString(), null, 1, null), null, 1, null);
    }

    public static final String o(q.c cVar) {
        s.i(cVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |ForeignKey {\n            |   referenceTable = '");
        sb2.append(cVar.referenceTable);
        sb2.append("',\n            |   onDelete = '");
        sb2.append(cVar.onDelete);
        sb2.append("',\n            |   onUpdate = '");
        sb2.append(cVar.onUpdate);
        sb2.append("',\n            |   columnNames = {");
        m(u.X0(cVar.columnNames));
        j0 j0Var = j0.f45804a;
        sb2.append(j0Var);
        sb2.append("\n            |   referenceColumnNames = {");
        l(u.X0(cVar.referenceColumnNames));
        sb2.append(j0Var);
        sb2.append("\n            |}\n        ");
        return x60.r.j(x60.r.p(sb2.toString(), null, 1, null), null, 1, null);
    }

    public static final String p(q.d dVar) {
        s.i(dVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |Index {\n            |   name = '");
        sb2.append(dVar.name);
        sb2.append("',\n            |   unique = '");
        sb2.append(dVar.unique);
        sb2.append("',\n            |   columns = {");
        m(dVar.columns);
        j0 j0Var = j0.f45804a;
        sb2.append(j0Var);
        sb2.append("\n            |   orders = {");
        l(dVar.orders);
        sb2.append(j0Var);
        sb2.append("\n            |}\n        ");
        return x60.r.j(x60.r.p(sb2.toString(), null, 1, null), null, 1, null);
    }

    public static final String q(q qVar) {
        List listN;
        s.i(qVar, "<this>");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("\n            |TableInfo {\n            |    name = '");
        sb2.append(qVar.name);
        sb2.append("',\n            |    columns = {");
        sb2.append(g(u.Y0(qVar.columns.values(), new a())));
        sb2.append("\n            |    foreignKeys = {");
        sb2.append(g(qVar.foreignKeys));
        sb2.append("\n            |    indices = {");
        Set<q.d> set = qVar.indices;
        if (set == null || (listN = u.Y0(set, new b())) == null) {
            listN = u.n();
        }
        sb2.append(g(listN));
        sb2.append("\n            |}\n        ");
        return x60.r.p(sb2.toString(), null, 1, null);
    }
}

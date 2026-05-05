package pv;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: FieldPath.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q extends e<q> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f61964b = w("__name__");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f61965c = w("__update_time__");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f61966d = w("__create_time__");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f61967e = new q(Collections.EMPTY_LIST);

    private q(List<String> list) {
        super(list);
    }

    public static q v(String str) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        int i11 = 0;
        boolean z11 = false;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '\\') {
                i11++;
                if (i11 == str.length()) {
                    throw new IllegalArgumentException("Trailing escape character is not allowed");
                }
                sb2.append(str.charAt(i11));
            } else if (cCharAt == '.') {
                if (z11) {
                    sb2.append(cCharAt);
                } else {
                    String string = sb2.toString();
                    if (string.isEmpty()) {
                        throw new IllegalArgumentException("Invalid field path (" + str + "). Paths must not be empty, begin with '.', end with '.', or contain '..'");
                    }
                    StringBuilder sb3 = new StringBuilder();
                    arrayList.add(string);
                    sb2 = sb3;
                }
            } else if (cCharAt == '`') {
                z11 = !z11;
            } else {
                sb2.append(cCharAt);
            }
            i11++;
        }
        String string2 = sb2.toString();
        if (!string2.isEmpty()) {
            arrayList.add(string2);
            return new q(arrayList);
        }
        throw new IllegalArgumentException("Invalid field path (" + str + "). Paths must not be empty, begin with '.', end with '.', or contain '..'");
    }

    public static q w(String str) {
        return new q(Collections.singletonList(str));
    }

    private static boolean y(String str) {
        if (str.isEmpty()) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != '_' && ((cCharAt < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z'))) {
            return false;
        }
        for (int i11 = 1; i11 < str.length(); i11++) {
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 != '_' && ((cCharAt2 < 'a' || cCharAt2 > 'z') && ((cCharAt2 < 'A' || cCharAt2 > 'Z') && (cCharAt2 < '0' || cCharAt2 > '9')))) {
                return false;
            }
        }
        return true;
    }

    @Override // pv.e
    public String c() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f61948a.size(); i11++) {
            if (i11 > 0) {
                sb2.append(".");
            }
            String strReplace = this.f61948a.get(i11).replace("\\", "\\\\").replace("`", "\\`");
            if (!y(strReplace)) {
                strReplace = '`' + strReplace + '`';
            }
            sb2.append(strReplace);
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // pv.e
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public q i(List<String> list) {
        return new q(list);
    }

    public boolean x() {
        return equals(f61964b);
    }
}

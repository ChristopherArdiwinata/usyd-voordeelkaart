package pv;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ResourcePath.java */
/* JADX INFO: loaded from: classes4.dex */
public final class t extends e<t> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final t f61979b = new t(Collections.EMPTY_LIST);

    private t(List<String> list) {
        super(list);
    }

    public static t v(List<String> list) {
        return list.isEmpty() ? f61979b : new t(list);
    }

    public static t w(@NonNull String str) {
        if (str.contains("//")) {
            throw new IllegalArgumentException("Invalid path (" + str + "). Paths must not contain // in them.");
        }
        String[] strArrSplit = str.split("/");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str2 : strArrSplit) {
            if (!str2.isEmpty()) {
                arrayList.add(str2);
            }
        }
        return new t(arrayList);
    }

    @Override // pv.e
    public String c() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < this.f61948a.size(); i11++) {
            if (i11 > 0) {
                sb2.append("/");
            }
            sb2.append(this.f61948a.get(i11));
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // pv.e
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public t i(List<String> list) {
        return new t(list);
    }
}

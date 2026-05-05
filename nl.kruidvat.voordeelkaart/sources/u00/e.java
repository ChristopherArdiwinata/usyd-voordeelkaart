package u00;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lu00/e;", "", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "code", "BRAND", "PRICE", "RATING", "criteo_release"}, k = 1, mv = {1, 9, 0})
public final class e {
    public static final e BRAND;
    public static final e PRICE;
    public static final e RATING;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ e[] f74950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ r30.a f74951c;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final String code;

    static {
        e eVar = new e("BRAND", 0, "brand");
        BRAND = eVar;
        e eVar2 = new e("PRICE", 1, "price");
        PRICE = eVar2;
        e eVar3 = new e("RATING", 2, "rating");
        RATING = eVar3;
        e[] eVarArr = {eVar, eVar2, eVar3};
        f74950b = eVarArr;
        f74951c = r30.b.a(eVarArr);
    }

    public e(String str, int i11, String str2) {
        this.code = str2;
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f74950b.clone();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCode() {
        return this.code;
    }
}

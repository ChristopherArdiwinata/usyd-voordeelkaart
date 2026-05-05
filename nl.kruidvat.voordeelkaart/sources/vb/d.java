package vb;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lvb/d;", "", "TW_B_SUCCESS", "TW_B_ERROR", "TW_B_APP_NOT_INSTALLED", "TwintSDK_release"}, k = 1, mv = {1, 9, 0})
public final class d {
    public static final d TW_B_APP_NOT_INSTALLED;
    public static final d TW_B_ERROR;
    public static final d TW_B_SUCCESS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ d[] f80422a;

    static {
        d dVar = new d("TW_B_SUCCESS", 0);
        TW_B_SUCCESS = dVar;
        d dVar2 = new d("TW_B_ERROR", 1);
        TW_B_ERROR = dVar2;
        d dVar3 = new d("TW_B_APP_NOT_INSTALLED", 2);
        TW_B_APP_NOT_INSTALLED = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f80422a = dVarArr;
        r30.b.a(dVarArr);
    }

    public d(String str, int i11) {
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f80422a.clone();
    }
}

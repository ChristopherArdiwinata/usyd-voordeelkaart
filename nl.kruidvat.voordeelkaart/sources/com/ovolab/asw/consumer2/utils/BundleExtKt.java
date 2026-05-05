package com.ovolab.asw.consumer2.utils;

import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import x60.r;

/* JADX INFO: compiled from: BundleExt.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000e\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000f\u001a+\u0010\u0011\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0010\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroid/os/Bundle;", "", "key", "", "value", "Ll30/j0;", "putDoubleOrIgnore", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Double;)V", "", "putLongOrIgnore", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/Long;)V", "putStringOrIgnore", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "", "putStringArrayListOrIgnore", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcelable;", "putParcelableListOrIgnore", "utils_appRelease"}, k = 2, mv = {2, 1, 0}, xi = com.adyen.threeds2.R.styleable.AppCompatTheme_checkboxStyle)
public final class BundleExtKt {
    public static final void putDoubleOrIgnore(Bundle bundle, String key, Double d11) {
        s.i(bundle, "<this>");
        s.i(key, "key");
        if (d11 != null) {
            bundle.putDouble(key, d11.doubleValue());
        }
    }

    public static final void putLongOrIgnore(Bundle bundle, String key, Long l11) {
        s.i(bundle, "<this>");
        s.i(key, "key");
        if (l11 != null) {
            bundle.putLong(key, l11.longValue());
        }
    }

    public static final void putParcelableListOrIgnore(Bundle bundle, String key, List<? extends Parcelable> list) {
        s.i(bundle, "<this>");
        s.i(key, "key");
        if (list != null) {
            bundle.putParcelableArrayList(key, new ArrayList<>(list));
        }
    }

    public static final void putStringArrayListOrIgnore(Bundle bundle, String key, List<String> list) {
        s.i(bundle, "<this>");
        s.i(key, "key");
        if (list != null) {
            bundle.putStringArrayList(key, new ArrayList<>(list));
        }
    }

    public static final void putStringOrIgnore(Bundle bundle, String key, String str) {
        s.i(bundle, "<this>");
        s.i(key, "key");
        if (str == null || r.q0(str)) {
            return;
        }
        bundle.putString(key, str);
    }
}

package jh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ol.c0;
import ol.j;

/* JADX INFO: compiled from: GooglePayViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Ljh/i;", "Lol/c0;", "<init>", "()V", "Lol/j;", "viewType", "Landroid/content/Context;", "context", "Lol/i;", "b", "(Lol/j;Landroid/content/Context;)Lol/i;", "Landroid/view/LayoutInflater;", "layoutInflater", "a", "(Lol/j;Landroid/view/LayoutInflater;)Lol/i;", "googlepay_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class i implements c0 {
    @Override // ol.c0
    public ol.i a(j viewType, LayoutInflater layoutInflater) {
        s.i(viewType, "viewType");
        s.i(layoutInflater, "layoutInflater");
        if (!s.e(viewType, e.f42191a)) {
            throw new IllegalArgumentException("Unsupported view type");
        }
        return new h(layoutInflater, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    @Override // ol.c0
    public ol.i b(j viewType, Context context) {
        s.i(viewType, "viewType");
        s.i(context, "context");
        if (!s.e(viewType, e.f42191a)) {
            throw new IllegalArgumentException("Unsupported view type");
        }
        return new h(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }
}

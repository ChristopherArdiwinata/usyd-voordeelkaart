package te;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import ol.c0;
import ol.i;
import ol.j;
import ql.t;
import te.a;
import ve.h0;
import ve.z;

/* JADX INFO: compiled from: CardViewProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lte/e;", "Lol/c0;", "<init>", "()V", "Lol/j;", "viewType", "Landroid/content/Context;", "context", "Lol/i;", "b", "(Lol/j;Landroid/content/Context;)Lol/i;", "Landroid/view/LayoutInflater;", "layoutInflater", "a", "(Lol/j;Landroid/view/LayoutInflater;)Lol/i;", "card_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class e implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f73578a = new e();

    private e() {
    }

    @Override // ol.c0
    public i a(j viewType, LayoutInflater layoutInflater) {
        s.i(viewType, "viewType");
        s.i(layoutInflater, "layoutInflater");
        if (viewType instanceof a.b) {
            return new z(layoutInflater, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        }
        if (viewType instanceof a.c) {
            Context context = layoutInflater.getContext();
            s.h(context, "getContext(...)");
            return new h0(context, null, 0, 6, null);
        }
        if (!(viewType instanceof a.C1097a)) {
            throw new IllegalArgumentException("Unsupported view type");
        }
        Context context2 = layoutInflater.getContext();
        s.h(context2, "getContext(...)");
        return new t(context2, null, 0, 6, null);
    }

    @Override // ol.c0
    public i b(j viewType, Context context) {
        s.i(viewType, "viewType");
        s.i(context, "context");
        if (viewType instanceof a.b) {
            return new z(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
        }
        if (viewType instanceof a.c) {
            return new h0(context, null, 0, 6, null);
        }
        if (!(viewType instanceof a.C1097a)) {
            throw new IllegalArgumentException("Unsupported view type");
        }
        return new t(context, null, 0, 6, null);
    }
}

package q8;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.r1;

/* JADX INFO: compiled from: Text.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0005\u0010\r¨\u0006\u000f"}, d2 = {"Lq8/g;", "", "<init>", "()V", "Lr8/a;", "b", "Lr8/a;", "a", "()Lr8/a;", "defaultTextColor", "Lq8/i;", "c", "Lq8/i;", "()Lq8/i;", "defaultTextStyle", "glance_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f62571a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final r8.a defaultTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle defaultTextStyle;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f62574d;

    static {
        r8.a aVarB = r8.c.b(r1.INSTANCE.a());
        defaultTextColor = aVarB;
        defaultTextStyle = new TextStyle(aVarB, null, null, null, null, null, null, R.styleable.AppCompatTheme_windowNoTitle, null);
        f62574d = 8;
    }

    private g() {
    }

    public final r8.a a() {
        return defaultTextColor;
    }

    public final TextStyle b() {
        return defaultTextStyle;
    }
}

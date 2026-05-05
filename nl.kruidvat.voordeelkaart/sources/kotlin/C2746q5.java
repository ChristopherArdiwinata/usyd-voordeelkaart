package kotlin;

import b6.m;
import com.adyen.threeds2.R;
import i6.LineHeightStyle;
import kotlin.AbstractC3870l3;
import kotlin.C3881n0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import x5.TextStyle;
import z30.a;

/* JADX INFO: renamed from: p3.q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Typography.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\n\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u001a\u0010\u000f\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\" \u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lx5/b4;", "Lb6/m;", "default", "f", "(Lx5/b4;Lb6/m;)Lx5/b4;", "Li6/h;", "a", "Li6/h;", "getDefaultLineHeightStyle", "()Li6/h;", "DefaultLineHeightStyle", "b", "Lx5/b4;", "d", "()Lx5/b4;", "DefaultTextStyle", "Lz3/l3;", "Lp3/o5;", "c", "Lz3/l3;", "e", "()Lz3/l3;", "LocalTypography", "material"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2746q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final LineHeightStyle f60689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final TextStyle f60690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AbstractC3870l3<Typography> f60691c;

    static {
        LineHeightStyle lineHeightStyle = new LineHeightStyle(LineHeightStyle.a.INSTANCE.a(), LineHeightStyle.d.INSTANCE.b(), (DefaultConstructorMarker) null);
        f60689a = lineHeightStyle;
        f60690b = TextStyle.c(TextStyle.INSTANCE.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, C2734p0.a(), lineHeightStyle, 0, 0, null, 15204351, null);
        f60691c = C3881n0.j(new a() { // from class: p3.p5
            @Override // z30.a
            public final Object invoke() {
                return C2746q5.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Typography b() {
        return new Typography(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public static final TextStyle d() {
        return f60690b;
    }

    public static final AbstractC3870l3<Typography> e() {
        return f60691c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextStyle f(TextStyle textStyle, m mVar) {
        return textStyle.j() != null ? textStyle : TextStyle.c(textStyle, 0L, 0L, null, null, null, mVar, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null);
    }
}

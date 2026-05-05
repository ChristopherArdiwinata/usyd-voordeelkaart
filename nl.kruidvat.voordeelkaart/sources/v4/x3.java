package v4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.m3;

/* JADX INFO: compiled from: RectangleShape.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0007\" \u0010\u0006\u001a\u00020\u00008\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0001\u0010\u0002\u0012\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0001\u0010\u0003¨\u0006\u0007"}, d2 = {"Lv4/e4;", "a", "Lv4/e4;", "()Lv4/e4;", "getRectangleShape$annotations", "()V", "RectangleShape", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e4 f80016a = new a();

    /* JADX INFO: compiled from: RectangleShape.kt */
    @Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"v4/x3$a", "Lv4/e4;", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/m3$b;", "b", "(JLl6/u;Ll6/e;)Lv4/m3$b;", "", "toString", "()Ljava/lang/String;", "ui-graphics"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements e4 {
        a() {
        }

        @Override // v4.e4
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public m3.b a(long size, l6.u layoutDirection, l6.e density) {
            return new m3.b(u4.l.c(size));
        }

        public String toString() {
            return "RectangleShape";
        }
    }

    public static final e4 a() {
        return f80016a;
    }
}

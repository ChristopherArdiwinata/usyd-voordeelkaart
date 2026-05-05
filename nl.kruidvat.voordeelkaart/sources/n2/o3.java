package n2;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import v4.e4;
import v4.m3;

/* JADX INFO: compiled from: ClipScrollableContainer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Ln2/o3;", "Lv4/e4;", "<init>", "()V", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Ll6/e;", "density", "Lv4/m3;", "a", "(JLl6/u;Ll6/e;)Lv4/m3;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class o3 implements e4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o3 f50742a = new o3();

    private o3() {
    }

    @Override // v4.e4
    public v4.m3 a(long size, l6.u layoutDirection, l6.e density) {
        float fO0 = density.O0(j0.b());
        return new m3.b(new u4.g(-fO0, 0.0f, Float.intBitsToFloat((int) (size >> 32)) + fO0, Float.intBitsToFloat((int) (size & 4294967295L))));
    }
}

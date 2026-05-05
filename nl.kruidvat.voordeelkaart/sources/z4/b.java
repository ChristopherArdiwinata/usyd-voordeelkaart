package z4;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.o;
import l6.s;
import v4.f3;
import v4.y2;

/* JADX INFO: compiled from: BitmapPainter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lv4/f3;", "image", "Ll6/o;", "srcOffset", "Ll6/s;", "srcSize", "Lv4/y2;", "filterQuality", "Lz4/a;", "a", "(Lv4/f3;JJI)Lz4/a;", "ui-graphics"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {
    public static final BitmapPainter a(f3 f3Var, long j11, long j12, int i11) {
        BitmapPainter bitmapPainter = new BitmapPainter(f3Var, j11, j12, null);
        bitmapPainter.n(i11);
        return bitmapPainter;
    }

    public static /* synthetic */ BitmapPainter b(f3 f3Var, long j11, long j12, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            j11 = o.INSTANCE.b();
        }
        long j13 = j11;
        if ((i12 & 4) != 0) {
            j12 = s.c((((long) f3Var.b()) & 4294967295L) | (((long) f3Var.c()) << 32));
        }
        long j14 = j12;
        if ((i12 & 8) != 0) {
            i11 = y2.INSTANCE.a();
        }
        return a(f3Var, j13, j14, i11);
    }
}

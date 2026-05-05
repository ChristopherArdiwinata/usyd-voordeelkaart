package kotlin;

import com.adyen.threeds2.R;
import i70.g;
import kotlin.Metadata;
import p30.h;
import p30.i;

/* JADX INFO: renamed from: j70.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lj70/o;", "T", "Li70/g;", "Lp30/h;", "context", "", "capacity", "Lh70/a;", "onBufferOverflow", "e", "(Lp30/h;ILh70/a;)Li70/g;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC2359o<T> extends g<T> {

    /* JADX INFO: renamed from: j70.o$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {
        public static /* synthetic */ g a(InterfaceC2359o interfaceC2359o, h hVar, int i11, h70.a aVar, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i12 & 1) != 0) {
                hVar = i.f60821a;
            }
            if ((i12 & 2) != 0) {
                i11 = -3;
            }
            if ((i12 & 4) != 0) {
                aVar = h70.a.SUSPEND;
            }
            return interfaceC2359o.e(hVar, i11, aVar);
        }
    }

    g<T> e(h context, int capacity, h70.a onBufferOverflow);
}

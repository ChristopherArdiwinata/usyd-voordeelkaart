package n3;

import com.adyen.threeds2.R;
import kotlin.InterfaceC2371a0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import v4.q3;
import x5.TextLayoutResult;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0011\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0010B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Ln3/p;", "", "Ll5/a0;", "layoutCoordinates", "Lx5/s3;", "textLayoutResult", "<init>", "(Ll5/a0;Lx5/s3;)V", "", "start", "end", "Lv4/q3;", "e", "(II)Lv4/q3;", "b", "(Ll5/a0;Lx5/s3;)Ln3/p;", "a", "Ll5/a0;", "d", "()Ll5/a0;", "Lx5/s3;", "g", "()Lx5/s3;", "", "f", "()Z", "shouldClip", "c", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class p {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f50988d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final p f50989e = new p(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2371a0 layoutCoordinates;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final TextLayoutResult textLayoutResult;

    /* JADX INFO: renamed from: n3.p$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ln3/p$a;", "", "<init>", "()V", "Ln3/p;", "Empty", "Ln3/p;", "a", "()Ln3/p;", "foundation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final p a() {
            return p.f50989e;
        }

        private Companion() {
        }
    }

    public p(InterfaceC2371a0 interfaceC2371a0, TextLayoutResult textLayoutResult) {
        this.layoutCoordinates = interfaceC2371a0;
        this.textLayoutResult = textLayoutResult;
    }

    public static /* synthetic */ p c(p pVar, InterfaceC2371a0 interfaceC2371a0, TextLayoutResult textLayoutResult, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i11 & 1) != 0) {
            interfaceC2371a0 = pVar.layoutCoordinates;
        }
        if ((i11 & 2) != 0) {
            textLayoutResult = pVar.textLayoutResult;
        }
        return pVar.b(interfaceC2371a0, textLayoutResult);
    }

    public final p b(InterfaceC2371a0 layoutCoordinates, TextLayoutResult textLayoutResult) {
        return new p(layoutCoordinates, textLayoutResult);
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final InterfaceC2371a0 getLayoutCoordinates() {
        return this.layoutCoordinates;
    }

    public q3 e(int start, int end) {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        if (textLayoutResult != null) {
            return textLayoutResult.z(start, end);
        }
        return null;
    }

    public boolean f() {
        TextLayoutResult textLayoutResult = this.textLayoutResult;
        return (textLayoutResult == null || i6.v.g(textLayoutResult.getLayoutInput().getOverflow(), i6.v.INSTANCE.e()) || !textLayoutResult.i()) ? false : true;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final TextLayoutResult getTextLayoutResult() {
        return this.textLayoutResult;
    }
}

package x5;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: TextMeasurer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lx5/q3;", "", "", "capacity", "<init>", "(I)V", "Lx5/r3;", "key", "Lx5/s3;", "a", "(Lx5/r3;)Lx5/s3;", "value", "Ll30/j0;", "b", "(Lx5/r3;Lx5/s3;)V", "Lf2/c0;", "Lx5/j;", "Lf2/c0;", "cache", "Lx5/j;", "singleSizeCacheInput", "c", "Lx5/s3;", "singleSizeCacheResult", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final f2.c0<j, TextLayoutResult> cache;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private j singleSizeCacheInput;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private TextLayoutResult singleSizeCacheResult;

    public q3(int i11) {
        this.cache = i11 != 1 ? new f2.c0<>(i11) : null;
    }

    public final TextLayoutResult a(TextLayoutInput key) {
        TextLayoutResult textLayoutResultD;
        j jVar = new j(key);
        f2.c0<j, TextLayoutResult> c0Var = this.cache;
        if (c0Var != null) {
            textLayoutResultD = c0Var.d(jVar);
        } else {
            if (!kotlin.jvm.internal.s.e(this.singleSizeCacheInput, jVar)) {
                return null;
            }
            textLayoutResultD = this.singleSizeCacheResult;
        }
        if (textLayoutResultD == null || textLayoutResultD.getMultiParagraph().getIntrinsics().b()) {
            return null;
        }
        return textLayoutResultD;
    }

    public final void b(TextLayoutInput key, TextLayoutResult value) {
        f2.c0<j, TextLayoutResult> c0Var = this.cache;
        if (c0Var != null) {
            c0Var.e(new j(key), value);
        } else {
            this.singleSizeCacheInput = new j(key);
            this.singleSizeCacheResult = value;
        }
    }
}

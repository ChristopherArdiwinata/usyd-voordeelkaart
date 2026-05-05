package rc;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import lc.ErrorResult;
import lc.SuccessResult;
import lc.i;
import rc.d;

/* JADX INFO: compiled from: NoneTransition.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lrc/c;", "Lrc/d;", "Lrc/e;", "target", "Llc/i;", "result", "<init>", "(Lrc/e;Llc/i;)V", "Ll30/j0;", "a", "()V", "Lrc/e;", "b", "Llc/i;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final e target;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final i result;

    /* JADX INFO: compiled from: NoneTransition.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lrc/c$a;", "Lrc/d$a;", "<init>", "()V", "Lrc/e;", "target", "Llc/i;", "result", "Lrc/d;", "a", "(Lrc/e;Llc/i;)Lrc/d;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements d.a {
        @Override // rc.d.a
        public d a(e target, i result) {
            return new c(target, result);
        }
    }

    public c(e eVar, i iVar) {
        this.target = eVar;
        this.result = iVar;
    }

    @Override // rc.d
    public void a() {
        i iVar = this.result;
        if (iVar instanceof SuccessResult) {
            this.target.c(((SuccessResult) iVar).getImage());
        } else {
            if (!(iVar instanceof ErrorResult)) {
                throw new NoWhenBranchMatchedException();
            }
            this.target.a(((ErrorResult) iVar).getImage());
        }
    }
}

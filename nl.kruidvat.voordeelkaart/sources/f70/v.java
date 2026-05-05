package f70;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lf70/v;", "Lf70/f2;", "Lf70/u;", "Lf70/w;", "childJob", "<init>", "(Lf70/w;)V", "", "cause", "Ll30/j0;", "x", "(Ljava/lang/Throwable;)V", "", "a", "(Ljava/lang/Throwable;)Z", "e", "Lf70/w;", "Lf70/b2;", "getParent", "()Lf70/b2;", "parent", "w", "()Z", "onCancelling", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class v extends f2 implements u {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final w childJob;

    public v(w wVar) {
        this.childJob = wVar;
    }

    @Override // f70.u
    public boolean a(Throwable cause) {
        return v().K(cause);
    }

    @Override // f70.u
    public b2 getParent() {
        return v();
    }

    @Override // f70.f2
    public boolean w() {
        return true;
    }

    @Override // f70.f2
    public void x(Throwable cause) {
        this.childJob.P0(v());
    }
}

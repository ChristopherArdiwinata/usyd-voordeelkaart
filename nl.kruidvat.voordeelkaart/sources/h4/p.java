package h4;

import com.adyen.threeds2.R;
import java.util.Set;
import kotlin.C3843h4;
import kotlin.InterfaceC3836g4;
import kotlin.Metadata;

/* JADX INFO: compiled from: RememberEventDispatcher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0013"}, d2 = {"Lh4/p;", "Lz3/g4;", "", "abandoning", "<init>", "(Ljava/util/Set;)V", "Ll30/j0;", "c", "()V", "h", "d", "a", "Ljava/util/Set;", "Lb4/c;", "Lz3/h4;", "b", "Lb4/c;", "()Lb4/c;", "pausedRemembers", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p implements InterfaceC3836g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Set<InterfaceC3836g4> abandoning;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final b4.c<C3843h4> pausedRemembers = new b4.c<>(new C3843h4[16], 0);

    public p(Set<InterfaceC3836g4> set) {
        this.abandoning = set;
    }

    public final b4.c<C3843h4> a() {
        return this.pausedRemembers;
    }

    @Override // kotlin.InterfaceC3836g4
    public void c() {
        b4.c<C3843h4> cVar = this.pausedRemembers;
        C3843h4[] c3843h4Arr = cVar.content;
        int size = cVar.getSize();
        for (int i11 = 0; i11 < size; i11++) {
            InterfaceC3836g4 wrapped = c3843h4Arr[i11].getWrapped();
            this.abandoning.remove(wrapped);
            wrapped.c();
        }
    }

    @Override // kotlin.InterfaceC3836g4
    public void d() {
    }

    @Override // kotlin.InterfaceC3836g4
    public void h() {
    }
}

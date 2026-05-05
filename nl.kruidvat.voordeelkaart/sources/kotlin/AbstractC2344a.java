package kotlin;

import com.adyen.threeds2.R;
import i70.p0;
import java.util.Arrays;
import kotlin.AbstractC2347c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import l30.j0;
import l30.u;
import m20.a;

/* JADX INFO: renamed from: j70.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\u00060\u0003j\u0002`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00028\u0000H$¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b2\u0006\u0010\n\u001a\u00020\tH$¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0011\u0010\u0012R8\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b2\u0010\u0010\u0013\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0$8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010%¨\u0006'"}, d2 = {"Lj70/a;", "Lj70/c;", a.f49005b, "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "j", "()Lj70/c;", "", "size", "", "k", "(I)[Lj70/c;", "i", "slot", "Ll30/j0;", "l", "(Lj70/c;)V", "value", "a", "[Lj70/c;", "n", "()[Lj70/c;", "slots", "b", "I", "m", "()I", "nCollectors", "c", "nextIndex", "Lj70/z;", "d", "Lj70/z;", "_subscriptionCount", "Li70/p0;", "()Li70/p0;", "subscriptionCount", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public abstract class AbstractC2344a<S extends AbstractC2347c<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private S[] slots;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int nCollectors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private int nextIndex;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private C2369z _subscriptionCount;

    public final p0<Integer> b() {
        C2369z c2369z;
        synchronized (this) {
            c2369z = this._subscriptionCount;
            if (c2369z == null) {
                c2369z = new C2369z(this.nCollectors);
                this._subscriptionCount = c2369z;
            }
        }
        return c2369z;
    }

    protected final S i() {
        S s11;
        C2369z c2369z;
        synchronized (this) {
            try {
                S[] sArr = this.slots;
                if (sArr == null) {
                    sArr = (S[]) k(2);
                    this.slots = sArr;
                } else if (this.nCollectors >= sArr.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                    s.h(objArrCopyOf, "copyOf(...)");
                    this.slots = (S[]) ((AbstractC2347c[]) objArrCopyOf);
                    sArr = (S[]) ((AbstractC2347c[]) objArrCopyOf);
                }
                int i11 = this.nextIndex;
                do {
                    s11 = sArr[i11];
                    if (s11 == null) {
                        s11 = (S) j();
                        sArr[i11] = s11;
                    }
                    i11++;
                    if (i11 >= sArr.length) {
                        i11 = 0;
                    }
                    s.g(s11, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!s11.a(this));
                this.nextIndex = i11;
                this.nCollectors++;
                c2369z = this._subscriptionCount;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c2369z != null) {
            c2369z.a0(1);
        }
        return s11;
    }

    protected abstract S j();

    protected abstract S[] k(int size);

    protected final void l(S slot) {
        C2369z c2369z;
        int i11;
        Continuation<j0>[] continuationArrB;
        synchronized (this) {
            try {
                int i12 = this.nCollectors - 1;
                this.nCollectors = i12;
                c2369z = this._subscriptionCount;
                if (i12 == 0) {
                    this.nextIndex = 0;
                }
                s.g(slot, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                continuationArrB = slot.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation<j0> continuation : continuationArrB) {
            if (continuation != null) {
                u.Companion companion = u.INSTANCE;
                continuation.resumeWith(u.b(j0.f45804a));
            }
        }
        if (c2369z != null) {
            c2369z.a0(-1);
        }
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    protected final int getNCollectors() {
        return this.nCollectors;
    }

    protected final S[] n() {
        return this.slots;
    }
}

package kotlin;

import com.adyen.threeds2.R;
import kotlin.InterfaceC3838h;
import kotlin.Metadata;

/* JADX INFO: renamed from: z3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CancellationHandle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bæ\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lz3/h;", "", "Ll30/j0;", "cancel", "()V", "a", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface InterfaceC3838h {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f91508a;

    void cancel();

    /* JADX INFO: renamed from: z3.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CancellationHandle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lz3/h$a;", "", "<init>", "()V", "Lz3/h;", "b", "Lz3/h;", "c", "()Lz3/h;", "Empty", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f91508a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final InterfaceC3838h Empty = new InterfaceC3838h() { // from class: z3.g
            @Override // kotlin.InterfaceC3838h
            public final void cancel() {
                InterfaceC3838h.Companion.b();
            }
        };

        private Companion() {
        }

        public final InterfaceC3838h c() {
            return Empty;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b() {
        }
    }
}

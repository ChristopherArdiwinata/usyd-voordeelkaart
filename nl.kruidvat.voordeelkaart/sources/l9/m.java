package l9;

import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import l9.f0;
import l9.w;

/* JADX INFO: compiled from: CachedPageEventFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u001aR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010%R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006*"}, d2 = {"Ll9/m;", "", "T", "<init>", "()V", "Ll9/f0$a;", "event", "Ll30/j0;", "e", "(Ll9/f0$a;)V", "Ll9/f0$b;", "c", "(Ll9/f0$b;)V", "Ll9/f0$c;", "d", "(Ll9/f0$c;)V", "Ll9/f0$d;", "f", "(Ll9/f0$d;)V", "Ll9/f0;", "a", "(Ll9/f0;)V", "", "b", "()Ljava/util/List;", "", "I", "placeholdersBefore", "placeholdersAfter", "Lkotlin/collections/m;", "Ll9/i1;", "Lkotlin/collections/m;", "pages", "Ll9/e0;", "Ll9/e0;", "sourceStates", "Ll9/x;", "Ll9/x;", "mediatorStates", "", "Z", "receivedFirstEvent", "paging-common"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private int placeholdersBefore;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int placeholdersAfter;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final kotlin.collections.m<TransformablePage<T>> pages = new kotlin.collections.m<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final e0 sourceStates = new e0();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private LoadStates mediatorStates;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean receivedFirstEvent;

    /* JADX INFO: compiled from: CachedPageEventFlow.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46850a;

        static {
            int[] iArr = new int[y.values().length];
            try {
                iArr[y.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[y.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[y.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f46850a = iArr;
        }
    }

    private final void c(f0.b<T> event) {
        this.sourceStates.b(event.getSourceLoadStates());
        this.mediatorStates = event.getMediatorLoadStates();
        int i11 = a.f46850a[event.getLoadType().ordinal()];
        if (i11 == 1) {
            this.placeholdersBefore = event.getPlaceholdersBefore();
            Iterator<Integer> it = f40.k.t(event.h().size() - 1, 0).iterator();
            while (it.hasNext()) {
                this.pages.addFirst(event.h().get(((kotlin.collections.o0) it).nextInt()));
            }
            return;
        }
        if (i11 == 2) {
            this.placeholdersAfter = event.getPlaceholdersAfter();
            this.pages.addAll(event.h());
        } else {
            if (i11 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            this.pages.clear();
            this.placeholdersAfter = event.getPlaceholdersAfter();
            this.placeholdersBefore = event.getPlaceholdersBefore();
            this.pages.addAll(event.h());
        }
    }

    private final void d(f0.c<T> event) {
        this.sourceStates.b(event.getSource());
        this.mediatorStates = event.getMediator();
    }

    private final void e(f0.a<T> event) {
        this.sourceStates.c(event.getLoadType(), w.NotLoading.INSTANCE.b());
        int i11 = a.f46850a[event.getLoadType().ordinal()];
        int i12 = 0;
        if (i11 == 1) {
            this.placeholdersBefore = event.getPlaceholdersRemaining();
            int iF = event.f();
            while (i12 < iF) {
                this.pages.removeFirst();
                i12++;
            }
            return;
        }
        if (i11 != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.placeholdersAfter = event.getPlaceholdersRemaining();
        int iF2 = event.f();
        while (i12 < iF2) {
            this.pages.removeLast();
            i12++;
        }
    }

    private final void f(f0.d<T> event) {
        if (event.getSourceLoadStates() != null) {
            this.sourceStates.b(event.getSourceLoadStates());
        }
        if (event.getMediatorLoadStates() != null) {
            this.mediatorStates = event.getMediatorLoadStates();
        }
        this.pages.clear();
        this.placeholdersAfter = 0;
        this.placeholdersBefore = 0;
        this.pages.add(new TransformablePage<>(0, event.c()));
    }

    public final void a(f0<T> event) {
        kotlin.jvm.internal.s.i(event, "event");
        this.receivedFirstEvent = true;
        if (event instanceof f0.b) {
            c((f0.b) event);
            return;
        }
        if (event instanceof f0.a) {
            e((f0.a) event);
        } else if (event instanceof f0.c) {
            d((f0.c) event);
        } else {
            if (!(event instanceof f0.d)) {
                throw new NoWhenBranchMatchedException();
            }
            f((f0.d) event);
        }
    }

    public final List<f0<T>> b() {
        if (!this.receivedFirstEvent) {
            return kotlin.collections.u.n();
        }
        ArrayList arrayList = new ArrayList();
        LoadStates loadStatesD = this.sourceStates.d();
        if (this.pages.isEmpty()) {
            arrayList.add(new f0.c(loadStatesD, this.mediatorStates));
            return arrayList;
        }
        arrayList.add(f0.b.INSTANCE.c(kotlin.collections.u.k1(this.pages), this.placeholdersBefore, this.placeholdersAfter, loadStatesD, this.mediatorStates));
        return arrayList;
    }
}

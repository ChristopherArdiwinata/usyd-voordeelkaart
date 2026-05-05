package xl;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h;
import androidx.recyclerview.widget.n;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.s;
import l30.j0;
import wl.b;
import z30.l;

/* JADX INFO: compiled from: UPIAppsAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u001e\u001fB+\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006 "}, d2 = {"Lxl/a;", "Landroidx/recyclerview/widget/n;", "Lwl/b;", "Lxl/d;", "Landroid/content/Context;", "context", "", "paymentMethod", "Lkotlin/Function1;", "Ll30/j0;", "onItemClickListener", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lz30/l;)V", "", "position", "g", "(I)I", "Landroid/view/ViewGroup;", "parent", "viewType", "G", "(Landroid/view/ViewGroup;I)Lxl/d;", "holder", "F", "(Lxl/d;I)V", "f", "Landroid/content/Context;", "Ljava/lang/String;", "h", "Lz30/l;", "a", "b", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends n<wl.b, d> {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final String paymentMethod;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final l<wl.b, j0> onItemClickListener;

    /* JADX INFO: renamed from: xl.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: UPIAppsAdapter.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lxl/a$a;", "Landroidx/recyclerview/widget/h$f;", "Lwl/b;", "<init>", "()V", "oldItem", "newItem", "", "e", "(Lwl/b;Lwl/b;)Z", "d", "", "f", "(Lwl/b;Lwl/b;)Ljava/lang/Object;", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class C1296a extends h.f<wl.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1296a f87635a = new C1296a();

        private C1296a() {
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(wl.b oldItem, wl.b newItem) {
            s.i(oldItem, "oldItem");
            s.i(newItem, "newItem");
            return oldItem.a(newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public boolean b(wl.b oldItem, wl.b newItem) {
            s.i(oldItem, "oldItem");
            s.i(newItem, "newItem");
            return oldItem.b(newItem);
        }

        @Override // androidx.recyclerview.widget.h.f
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public Object c(wl.b oldItem, wl.b newItem) {
            s.i(oldItem, "oldItem");
            s.i(newItem, "newItem");
            return oldItem.c(newItem);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: UPIAppsAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lxl/a$b;", "", "", "id", "<init>", "(Ljava/lang/String;II)V", "I", "c", "()I", "VIEW_TYPE_PAYMENT_APP", "VIEW_TYPE_GENERIC_APP", "upi_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        private final int id;
        public static final b VIEW_TYPE_PAYMENT_APP = new b("VIEW_TYPE_PAYMENT_APP", 0, 0);
        public static final b VIEW_TYPE_GENERIC_APP = new b("VIEW_TYPE_GENERIC_APP", 1, 1);

        static {
            b[] bVarArrA = a();
            $VALUES = bVarArrA;
            $ENTRIES = r30.b.a(bVarArrA);
        }

        private b(String str, int i11, int i12) {
            this.id = i12;
        }

        private static final /* synthetic */ b[] a() {
            return new b[]{VIEW_TYPE_PAYMENT_APP, VIEW_TYPE_GENERIC_APP};
        }

        public static r30.a<b> b() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getId() {
            return this.id;
        }
    }

    /* JADX INFO: compiled from: UPIAppsAdapter.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f87637a;

        static {
            int[] iArr = new int[b.values().length];
            try {
                iArr[b.VIEW_TYPE_PAYMENT_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.VIEW_TYPE_GENERIC_APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f87637a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, String paymentMethod, l<? super wl.b, j0> onItemClickListener) {
        super(C1296a.f87635a);
        s.i(context, "context");
        s.i(paymentMethod, "paymentMethod");
        s.i(onItemClickListener, "onItemClickListener");
        this.context = context;
        this.paymentMethod = paymentMethod;
        this.onItemClickListener = onItemClickListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(d holder, int position) {
        s.i(holder, "holder");
        wl.b bVarC = C(position);
        s.h(bVarC, "getItem(...)");
        holder.O(bVarC, this.onItemClickListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public d s(ViewGroup parent, int viewType) {
        s.i(parent, "parent");
        int i11 = c.f87637a[b.b().get(viewType).ordinal()];
        if (i11 == 1) {
            tl.a aVarC = tl.a.c(LayoutInflater.from(this.context), parent, false);
            s.h(aVarC, "inflate(...)");
            return new f(aVarC, this.paymentMethod);
        }
        if (i11 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        tl.b bVarC = tl.b.c(LayoutInflater.from(this.context), parent, false);
        s.h(bVarC, "inflate(...)");
        return new xl.c(bVarC);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public int g(int position) {
        wl.b bVarC = C(position);
        if (bVarC instanceof b.PaymentApp) {
            return b.VIEW_TYPE_PAYMENT_APP.getId();
        }
        if (bVarC instanceof b.GenericApp) {
            return b.VIEW_TYPE_GENERIC_APP.getId();
        }
        throw new NoWhenBranchMatchedException();
    }
}

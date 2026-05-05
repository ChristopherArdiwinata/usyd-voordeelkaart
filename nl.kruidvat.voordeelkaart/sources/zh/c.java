package zh;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import com.modiface.mfecommon.utils.h;
import f70.o0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.p;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u;
import l30.j0;
import ol.i;
import sf.b;
import x60.r;
import yh.IssuerListInputData;
import yh.IssuerModel;
import z30.l;

/* JADX INFO: compiled from: IssuerListRecyclerView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010&R\u001e\u0010)\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010(¨\u0006*"}, d2 = {"Lzh/c;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "b", "(Landroid/content/Context;)V", "Lyh/e;", "issuerModel", "c", "(Lyh/e;)V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "()V", "", "enabled", "setEnabled", "(Z)V", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Luh/a;", "a", "Luh/a;", "binding", "Landroid/content/Context;", "Lxh/c;", "Lxh/c;", "issuerListDelegate", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final uh.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private xh.c<?, ?> issuerListDelegate;

    /* JADX INFO: compiled from: IssuerListRecyclerView.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    /* synthetic */ class a extends p implements l<IssuerModel, j0> {
        a(Object obj) {
            super(1, obj, c.class, "onItemClicked", "onItemClicked(Lcom/adyen/checkout/issuerlist/internal/ui/model/IssuerModel;)V", 0);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(IssuerModel issuerModel) {
            m(issuerModel);
            return j0.f45804a;
        }

        public final void m(IssuerModel p02) {
            s.i(p02, "p0");
            ((c) this.receiver).c(p02);
        }
    }

    /* JADX INFO: compiled from: IssuerListRecyclerView.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lyh/c;", "Ll30/j0;", "a", "(Lyh/c;)V"}, k = 3, mv = {1, 9, 0})
    static final class b extends u implements l<IssuerListInputData, j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ IssuerModel f93400b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(IssuerModel issuerModel) {
            super(1);
            this.f93400b = issuerModel;
        }

        public final void a(IssuerListInputData updateInputData) {
            s.i(updateInputData, "$this$updateInputData");
            updateInputData.b(this.f93400b);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ j0 invoke(IssuerListInputData issuerListInputData) {
            a(issuerListInputData);
            return j0.f45804a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(IssuerModel issuerModel) {
        sf.a aVar = sf.a.DEBUG;
        b.Companion companion = sf.b.INSTANCE;
        xh.c<?, ?> cVar = null;
        if (companion.a().b(aVar)) {
            String name = c.class.getName();
            s.f(name);
            String strC1 = r.c1(r.g1(name, '$', null, 2, null), h.f20778d, null, 2, null);
            if (strC1.length() != 0) {
                name = r.I0(strC1, "Kt");
            }
            sf.b bVarA = companion.a();
            bVarA.a(aVar, "CO." + name, "onItemClicked - " + issuerModel.getName(), null);
        }
        xh.c<?, ?> cVar2 = this.issuerListDelegate;
        if (cVar2 == null) {
            s.y("issuerListDelegate");
            cVar2 = null;
        }
        cVar2.a(new b(issuerModel));
        xh.c<?, ?> cVar3 = this.issuerListDelegate;
        if (cVar3 == null) {
            s.y("issuerListDelegate");
        } else {
            cVar = cVar3;
        }
        cVar.l();
    }

    @Override // ol.i
    public void q(nf.b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof xh.c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        xh.c<?, ?> cVar = (xh.c) delegate;
        this.issuerListDelegate = cVar;
        this.localizedContext = localizedContext;
        b(localizedContext);
        RecyclerView recyclerView = this.binding.f76172b;
        zh.a aVar = new zh.a(cVar.X(), cVar.getComponentParams().getHideIssuerLogos(), new a(this));
        aVar.E(cVar.g());
        recyclerView.setAdapter(aVar);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.binding.f76172b.setEnabled(enabled);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ c(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        uh.a aVarB = uh.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }

    private final void b(Context localizedContext) {
    }
}

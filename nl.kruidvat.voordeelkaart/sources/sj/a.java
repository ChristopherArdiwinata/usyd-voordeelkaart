package sj;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.adyen.checkout.core.Environment;
import com.adyen.threeds2.R;
import f70.o0;
import java.util.List;
import kl.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import nf.b;
import nj.h;
import ol.i;
import ol.p;
import pj.c;
import ql.w;
import rl.m;

/* JADX INFO: compiled from: PayByBankUSView.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001c\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010!R\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010#R\u0016\u0010\u0017\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lsj/a;", "Landroid/widget/LinearLayout;", "Lol/i;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "localizedContext", "Ll30/j0;", "b", "(Landroid/content/Context;)V", "c", "()V", "", "Lpl/i;", "brands", "a", "(Ljava/util/List;)V", "Lnf/b;", "delegate", "Lf70/o0;", "coroutineScope", "q", "(Lnf/b;Lf70/o0;Landroid/content/Context;)V", "p", "Landroid/view/View;", "getView", "()Landroid/view/View;", "Loj/a;", "Loj/a;", "binding", "Landroid/content/Context;", "Lpj/c;", "Lpj/c;", "Lql/w;", "d", "Lql/w;", "logoTextAdapter", "paybybank-us_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class a extends LinearLayout implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final oj.a binding;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Context localizedContext;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private c delegate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private w logoTextAdapter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context) {
        this(context, null, 0, 6, null);
        s.i(context, "context");
    }

    private final void a(List<? extends pl.i> brands) {
        if (this.logoTextAdapter == null) {
            Context context = this.localizedContext;
            if (context == null) {
                s.y("localizedContext");
                context = null;
            }
            w wVar = new w(context);
            this.logoTextAdapter = wVar;
            this.binding.f58131c.setAdapter(wVar);
        }
        w wVar2 = this.logoTextAdapter;
        if (wVar2 != null) {
            wVar2.E(brands);
        }
    }

    private final void b(Context localizedContext) {
        TextView textViewTitle = this.binding.f58134f;
        s.h(textViewTitle, "textViewTitle");
        m.l(textViewTitle, h.f52778c, localizedContext, false, 4, null);
        TextView textViewDisclaimerHeader = this.binding.f58133e;
        s.h(textViewDisclaimerHeader, "textViewDisclaimerHeader");
        m.l(textViewDisclaimerHeader, h.f52777b, localizedContext, false, 4, null);
        TextView textViewDisclaimerBody = this.binding.f58132d;
        s.h(textViewDisclaimerBody, "textViewDisclaimerBody");
        m.l(textViewDisclaimerBody, h.f52776a, localizedContext, false, 4, null);
    }

    private final void c() {
        ImageView imageViewLogo = this.binding.f58130b;
        s.h(imageViewLogo, "imageViewLogo");
        c cVar = this.delegate;
        c cVar2 = null;
        if (cVar == null) {
            s.y("delegate");
            cVar = null;
        }
        Environment environment = cVar.getComponentParams().getEnvironment();
        c cVar3 = this.delegate;
        if (cVar3 == null) {
            s.y("delegate");
        } else {
            cVar2 = cVar3;
        }
        p.i(imageViewLogo, environment, cVar2.X(), null, null, null, 0, 0, R.styleable.AppCompatTheme_windowMinWidthMajor, null);
    }

    @Override // ol.i
    public void q(b delegate, o0 coroutineScope, Context localizedContext) {
        s.i(delegate, "delegate");
        s.i(coroutineScope, "coroutineScope");
        s.i(localizedContext, "localizedContext");
        if (!(delegate instanceof c)) {
            throw new IllegalArgumentException("Unsupported delegate type");
        }
        c cVar = (c) delegate;
        this.delegate = cVar;
        this.localizedContext = localizedContext;
        b(localizedContext);
        c();
        a(cVar.b().a());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        s.i(context, "context");
    }

    public /* synthetic */ a(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        s.i(context, "context");
        oj.a aVarB = oj.a.b(LayoutInflater.from(context), this);
        s.h(aVarB, "inflate(...)");
        this.binding = aVarB;
        setOrientation(1);
        setPadding(0, (int) getResources().getDimension(d.f44801b), 0, 0);
    }

    @Override // ol.i
    public View getView() {
        return this;
    }

    @Override // ol.i
    public void p() {
    }
}

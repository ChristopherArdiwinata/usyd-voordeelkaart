package kotlin;

import c40.ObservableProperty;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import g40.l;
import kotlin.AbstractC2495i;
import kotlin.InterfaceC2506t;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.o0;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.z;
import l6.i;

/* JADX INFO: renamed from: o6.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ConstrainScope.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\bF\b\u0007\u0018\u00002\u00020\u0001:\u0003\u001f%!B\u0019\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JR\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0003\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013JR\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\n2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010\u001a\u001a\u00020\n2\b\b\u0003\u0010\u0010\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0003\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0003\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b!\u0010 R\u001a\u0010\u0002\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010,\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b!\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\b\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0017\u00104\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b3\u00101R\u0017\u0010\u0015\u001a\u0002058\u0006¢\u0006\f\n\u0004\b'\u00106\u001a\u0004\b7\u00108R\u0017\u0010\t\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b9\u0010/\u001a\u0004\b9\u00101R\u0017\u0010;\u001a\u00020-8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b:\u00101R\u0017\u0010\u0016\u001a\u0002058\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b2\u00108R\u0017\u0010@\u001a\u00020<8\u0006¢\u0006\f\n\u0004\b7\u0010=\u001a\u0004\b>\u0010?R+\u0010H\u001a\u00020A2\u0006\u0010B\u001a\u00020A8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR+\u0010K\u001a\u00020A2\u0006\u0010B\u001a\u00020A8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010C\u001a\u0004\bI\u0010E\"\u0004\bJ\u0010GR+\u0010S\u001a\u00020L2\u0006\u0010B\u001a\u00020L8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010[\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u000f8\u0006@FX\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR+\u0010_\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bJ\u0010\\\u001a\u0004\b]\u0010X\"\u0004\b^\u0010ZR+\u0010c\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b`\u0010\\\u001a\u0004\ba\u0010X\"\u0004\bb\u0010ZR+\u0010f\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bQ\u0010\\\u001a\u0004\bd\u0010X\"\u0004\be\u0010ZR+\u0010i\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bF\u0010\\\u001a\u0004\bg\u0010X\"\u0004\bh\u0010ZR+\u0010m\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bj\u0010\\\u001a\u0004\bk\u0010X\"\u0004\bl\u0010ZR1\u0010r\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010X\"\u0004\bq\u0010ZR1\u0010v\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bs\u0010o\u001a\u0004\bt\u0010X\"\u0004\bu\u0010ZR1\u0010z\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n8F@FX\u0086\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\bw\u0010o\u001a\u0004\bx\u0010X\"\u0004\by\u0010ZR+\u0010~\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b{\u0010\\\u001a\u0004\b|\u0010X\"\u0004\b}\u0010ZR.\u0010\u0082\u0001\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0014\n\u0004\b\u007f\u0010\\\u001a\u0005\b\u0080\u0001\u0010X\"\u0005\b\u0081\u0001\u0010ZR/\u0010\u0086\u0001\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0083\u0001\u0010\\\u001a\u0005\b\u0084\u0001\u0010X\"\u0005\b\u0085\u0001\u0010ZR/\u0010\u008a\u0001\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0015\n\u0005\b\u0087\u0001\u0010\\\u001a\u0005\b\u0088\u0001\u0010X\"\u0005\b\u0089\u0001\u0010ZR.\u0010\u008e\u0001\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u000f8\u0006@FX\u0087\u000e¢\u0006\u0015\n\u0005\b\u008b\u0001\u0010V\u001a\u0005\b\u008c\u0001\u0010X\"\u0005\b\u008d\u0001\u0010ZR-\u0010\u0091\u0001\u001a\u00020\u000f2\u0006\u0010T\u001a\u00020\u000f8\u0006@FX\u0087\u000e¢\u0006\u0014\n\u0005\b\u008f\u0001\u0010V\u001a\u0005\b\u0090\u0001\u0010X\"\u0004\b`\u0010Z\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0092\u0001"}, d2 = {"Lo6/e;", "", "id", "Landroidx/constraintlayout/core/parser/d;", "containerObject", "<init>", "(Ljava/lang/Object;Landroidx/constraintlayout/core/parser/d;)V", "Lo6/i$c;", "start", "end", "Ll6/i;", "startMargin", "endMargin", "startGoneMargin", "endGoneMargin", "", "bias", "Ll30/j0;", "l", "(Lo6/i$c;Lo6/i$c;FFFFF)V", "Lo6/i$b;", "top", "bottom", "topMargin", "bottomMargin", "topGoneMargin", "bottomGoneMargin", "k", "(Lo6/i$b;Lo6/i$b;FFFFF)V", "Lo6/f;", "other", "a", "(Lo6/f;F)V", "c", "Ljava/lang/Object;", "getId$constraintlayout_compose_release", "()Ljava/lang/Object;", "b", "Landroidx/constraintlayout/core/parser/d;", "f", "()Landroidx/constraintlayout/core/parser/d;", "Lo6/f;", "h", "()Lo6/f;", "parent", "Lo6/e0;", "d", "Lo6/e0;", "i", "()Lo6/e0;", "e", "getAbsoluteLeft", "absoluteLeft", "Lo6/w;", "Lo6/w;", "j", "()Lo6/w;", "g", "getAbsoluteRight", "absoluteRight", "Lo6/d;", "Lo6/d;", "getBaseline", "()Lo6/d;", "baseline", "Lo6/t;", "<set-?>", "Lo6/e$a;", "getWidth", "()Lo6/t;", "r", "(Lo6/t;)V", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", "o", OTUXParamsKeys.OT_UX_HEIGHT, "Lo6/f0;", "m", "Lo6/e$d;", "getVisibility", "()Lo6/f0;", "q", "(Lo6/f0;)V", "visibility", "value", "n", "F", "getAlpha", "()F", "setAlpha", "(F)V", "alpha", "Lo6/e$c;", "getScaleX", "setScaleX", "scaleX", "p", "getScaleY", "setScaleY", "scaleY", "getRotationX", "setRotationX", "rotationX", "getRotationY", "setRotationY", "rotationY", "s", "getRotationZ", "setRotationZ", "rotationZ", "t", "Lo6/e$b;", "getTranslationX-D9Ej5fM", "setTranslationX-0680j_4", "translationX", "u", "getTranslationY-D9Ej5fM", "setTranslationY-0680j_4", "translationY", "v", "getTranslationZ-D9Ej5fM", "setTranslationZ-0680j_4", "translationZ", "w", "getPivotX", "setPivotX", "pivotX", "x", "getPivotY", "setPivotY", "pivotY", "y", "getHorizontalChainWeight", "setHorizontalChainWeight", "horizontalChainWeight", "z", "getVerticalChainWeight", "setVerticalChainWeight", "verticalChainWeight", "A", "getHorizontalBias", "setHorizontalBias", "horizontalBias", "B", "getVerticalBias", "verticalBias", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C2489e {
    static final /* synthetic */ l<Object>[] C = {o0.f(new z(C2489e.class, OTUXParamsKeys.OT_UX_WIDTH, "getWidth()Landroidx/constraintlayout/compose/Dimension;", 0)), o0.f(new z(C2489e.class, OTUXParamsKeys.OT_UX_HEIGHT, "getHeight()Landroidx/constraintlayout/compose/Dimension;", 0)), o0.f(new z(C2489e.class, "visibility", "getVisibility()Landroidx/constraintlayout/compose/Visibility;", 0)), o0.f(new z(C2489e.class, "scaleX", "getScaleX()F", 0)), o0.f(new z(C2489e.class, "scaleY", "getScaleY()F", 0)), o0.f(new z(C2489e.class, "rotationX", "getRotationX()F", 0)), o0.f(new z(C2489e.class, "rotationY", "getRotationY()F", 0)), o0.f(new z(C2489e.class, "rotationZ", "getRotationZ()F", 0)), o0.f(new z(C2489e.class, "translationX", "getTranslationX-D9Ej5fM()F", 0)), o0.f(new z(C2489e.class, "translationY", "getTranslationY-D9Ej5fM()F", 0)), o0.f(new z(C2489e.class, "translationZ", "getTranslationZ-D9Ej5fM()F", 0)), o0.f(new z(C2489e.class, "pivotX", "getPivotX()F", 0)), o0.f(new z(C2489e.class, "pivotY", "getPivotY()F", 0)), o0.f(new z(C2489e.class, "horizontalChainWeight", "getHorizontalChainWeight()F", 0)), o0.f(new z(C2489e.class, "verticalChainWeight", "getVerticalChainWeight()F", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private float horizontalBias;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private float verticalBias;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Object id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final androidx.constraintlayout.core.parser.d containerObject;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final C2491f parent = new C2491f("parent");

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2490e0 start;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2490e0 absoluteLeft;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2509w top;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2490e0 end;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2490e0 absoluteRight;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2509w bottom;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC2487d baseline;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final a width;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final a height;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final d visibility;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final c scaleX;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final c scaleY;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final c rotationX;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final c rotationY;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final c rotationZ;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final b translationX;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final b translationY;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final b translationZ;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final c pivotX;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final c pivotY;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final c horizontalChainWeight;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final c verticalChainWeight;

    /* JADX INFO: renamed from: o6.e$a */
    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u000b\u001a\u00020\n2\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lo6/e$a;", "Lc40/b;", "Lo6/t;", "initialValue", "<init>", "(Lo6/e;Lo6/t;)V", "Lg40/l;", "property", "oldValue", "newValue", "Ll30/j0;", "d", "(Lg40/l;Lo6/t;Lo6/t;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class a extends ObservableProperty<InterfaceC2506t> {
        public a(InterfaceC2506t interfaceC2506t) {
            super(interfaceC2506t);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // c40.ObservableProperty
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(l<?> property, InterfaceC2506t oldValue, InterfaceC2506t newValue) {
            androidx.constraintlayout.core.parser.d containerObject = C2489e.this.getContainerObject();
            String name = property.getName();
            s.g(newValue, "null cannot be cast to non-null type androidx.constraintlayout.compose.DimensionDescription");
            containerObject.O(name, ((C2507u) newValue).a());
        }
    }

    /* JADX INFO: renamed from: o6.e$b */
    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J.\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, d2 = {"Lo6/e$b;", "Lc40/b;", "Ll6/i;", "initialValue", "", "nameOverride", "<init>", "(Lo6/e;FLjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lg40/l;", "property", "oldValue", "newValue", "Ll30/j0;", "d", "(Lg40/l;FF)V", "b", "Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class b extends ObservableProperty<i> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String nameOverride;

        public /* synthetic */ b(C2489e c2489e, float f11, String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(f11, str);
        }

        @Override // c40.ObservableProperty
        public /* bridge */ /* synthetic */ void b(l lVar, i iVar, i iVar2) {
            d(lVar, iVar.getValue(), iVar2.getValue());
        }

        protected void d(l<?> property, float oldValue, float newValue) {
            if (Float.isNaN(newValue)) {
                return;
            }
            androidx.constraintlayout.core.parser.d containerObject = C2489e.this.getContainerObject();
            String name = this.nameOverride;
            if (name == null) {
                name = property.getName();
            }
            containerObject.P(name, newValue);
        }

        private b(float f11, String str) {
            super(i.d(f11));
            this.nameOverride = str;
        }

        public /* synthetic */ b(C2489e c2489e, float f11, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(c2489e, f11, (i11 & 2) != 0 ? null : str, null);
        }
    }

    /* JADX INFO: renamed from: o6.e$d */
    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J+\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"o6/e$d", "Lc40/b;", "Lo6/f0;", "Lg40/l;", "property", "oldValue", "newValue", "Ll30/j0;", "d", "(Lg40/l;Lo6/f0;Lo6/f0;)V", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class d extends ObservableProperty<C2492f0> {
        d(C2492f0 c2492f0) {
            super(c2492f0);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // c40.ObservableProperty
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void b(l<?> property, C2492f0 oldValue, C2492f0 newValue) {
            C2489e.this.getContainerObject().Q(property.getName(), newValue.getName());
        }
    }

    public C2489e(Object obj, androidx.constraintlayout.core.parser.d dVar) {
        this.id = obj;
        this.containerObject = dVar;
        this.start = new C2504r(-2, dVar);
        this.absoluteLeft = new C2504r(0, dVar);
        this.top = new C2494h(0, dVar);
        this.end = new C2504r(-1, dVar);
        this.absoluteRight = new C2504r(1, dVar);
        this.bottom = new C2494h(1, dVar);
        this.baseline = new C2493g(dVar);
        InterfaceC2506t.Companion companion = InterfaceC2506t.INSTANCE;
        this.width = new a(companion.d());
        this.height = new a(companion.d());
        this.visibility = new d(C2492f0.INSTANCE.c());
        this.alpha = 1.0f;
        this.scaleX = new c(this, 1.0f, null, 2, null);
        int i11 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        String str = null;
        this.scaleY = new c(this, 1.0f, str, i11, defaultConstructorMarker);
        float f11 = 0.0f;
        this.rotationX = new c(this, f11, str, i11, defaultConstructorMarker);
        this.rotationY = new c(this, f11, str, i11, defaultConstructorMarker);
        this.rotationZ = new c(this, f11, str, i11, defaultConstructorMarker);
        float f12 = 0;
        this.translationX = new b(this, i.j(f12), str, i11, defaultConstructorMarker);
        this.translationY = new b(this, i.j(f12), str, i11, defaultConstructorMarker);
        this.translationZ = new b(this, i.j(f12), str, i11, defaultConstructorMarker);
        float f13 = 0.5f;
        this.pivotX = new c(this, f13, str, i11, defaultConstructorMarker);
        this.pivotY = new c(this, f13, str, i11, defaultConstructorMarker);
        this.horizontalChainWeight = new c(Float.NaN, "hWeight");
        this.verticalChainWeight = new c(Float.NaN, "vWeight");
        this.horizontalBias = 0.5f;
        this.verticalBias = 0.5f;
    }

    public static /* synthetic */ void b(C2489e c2489e, C2491f c2491f, float f11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f11 = 0.5f;
        }
        c2489e.a(c2491f, f11);
    }

    public static /* synthetic */ void d(C2489e c2489e, C2491f c2491f, float f11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f11 = 0.5f;
        }
        c2489e.c(c2491f, f11);
    }

    public static /* synthetic */ void m(C2489e c2489e, AbstractC2495i.HorizontalAnchor horizontalAnchor, AbstractC2495i.HorizontalAnchor horizontalAnchor2, float f11, float f12, float f13, float f14, float f15, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f11 = i.j(0);
        }
        float f16 = f11;
        if ((i11 & 8) != 0) {
            f12 = i.j(0);
        }
        float f17 = f12;
        if ((i11 & 16) != 0) {
            f13 = i.j(0);
        }
        c2489e.k(horizontalAnchor, horizontalAnchor2, f16, f17, f13, (i11 & 32) != 0 ? i.j(0) : f14, (i11 & 64) != 0 ? 0.5f : f15);
    }

    public static /* synthetic */ void n(C2489e c2489e, AbstractC2495i.VerticalAnchor verticalAnchor, AbstractC2495i.VerticalAnchor verticalAnchor2, float f11, float f12, float f13, float f14, float f15, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f11 = i.j(0);
        }
        float f16 = f11;
        if ((i11 & 8) != 0) {
            f12 = i.j(0);
        }
        float f17 = f12;
        if ((i11 & 16) != 0) {
            f13 = i.j(0);
        }
        c2489e.l(verticalAnchor, verticalAnchor2, f16, f17, f13, (i11 & 32) != 0 ? i.j(0) : f14, (i11 & 64) != 0 ? 0.5f : f15);
    }

    public final void a(C2491f other, float bias) {
        n(this, other.getStart(), other.getEnd(), 0.0f, 0.0f, 0.0f, 0.0f, bias, 60, null);
    }

    public final void c(C2491f other, float bias) {
        m(this, other.getTop(), other.getBottom(), 0.0f, 0.0f, 0.0f, 0.0f, bias, 60, null);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final InterfaceC2509w getBottom() {
        return this.bottom;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final androidx.constraintlayout.core.parser.d getContainerObject() {
        return this.containerObject;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final InterfaceC2490e0 getEnd() {
        return this.end;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final C2491f getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final InterfaceC2490e0 getStart() {
        return this.start;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final InterfaceC2509w getTop() {
        return this.top;
    }

    public final void k(AbstractC2495i.HorizontalAnchor top, AbstractC2495i.HorizontalAnchor bottom, float topMargin, float bottomMargin, float topGoneMargin, float bottomGoneMargin, float bias) {
        this.top.a(top, topMargin, topGoneMargin);
        this.bottom.a(bottom, bottomMargin, bottomGoneMargin);
        this.containerObject.P("vBias", bias);
    }

    public final void l(AbstractC2495i.VerticalAnchor start, AbstractC2495i.VerticalAnchor end, float startMargin, float endMargin, float startGoneMargin, float endGoneMargin, float bias) {
        this.start.b(start, startMargin, startGoneMargin);
        this.end.b(end, endMargin, endGoneMargin);
        this.containerObject.P("hRtlBias", bias);
    }

    public final void o(InterfaceC2506t interfaceC2506t) {
        this.height.a(this, C[1], interfaceC2506t);
    }

    public final void p(float f11) {
        this.verticalBias = f11;
        if (Float.isNaN(f11)) {
            return;
        }
        this.containerObject.P("vBias", f11);
    }

    public final void q(C2492f0 c2492f0) {
        this.visibility.a(this, C[2], c2492f0);
    }

    public final void r(InterfaceC2506t interfaceC2506t) {
        this.width.a(this, C[0], interfaceC2506t);
    }

    /* JADX INFO: renamed from: o6.e$c */
    /* JADX INFO: compiled from: ConstrainScope.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lo6/e$c;", "Lc40/b;", "", "initialValue", "", "nameOverride", "<init>", "(Lo6/e;FLjava/lang/String;)V", "Lg40/l;", "property", "oldValue", "newValue", "Ll30/j0;", "d", "(Lg40/l;FF)V", "b", "Ljava/lang/String;", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class c extends ObservableProperty<Float> {

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final String nameOverride;

        public c(float f11, String str) {
            super(Float.valueOf(f11));
            this.nameOverride = str;
        }

        @Override // c40.ObservableProperty
        public /* bridge */ /* synthetic */ void b(l lVar, Float f11, Float f12) {
            d(lVar, f11.floatValue(), f12.floatValue());
        }

        protected void d(l<?> property, float oldValue, float newValue) {
            if (Float.isNaN(newValue)) {
                return;
            }
            androidx.constraintlayout.core.parser.d containerObject = C2489e.this.getContainerObject();
            String name = this.nameOverride;
            if (name == null) {
                name = property.getName();
            }
            containerObject.P(name, newValue);
        }

        public /* synthetic */ c(C2489e c2489e, float f11, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(f11, (i11 & 2) != 0 ? null : str);
        }
    }
}

package kotlin;

import android.content.ComponentName;
import android.content.Context;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import l6.l;

/* JADX INFO: renamed from: f8.m1, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: RemoteViewsTranslator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b*\b\u0080\b\u0018\u00002\u00020\u0001B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u0004¢\u0006\u0004\b \u0010!J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J \u0010&\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u0012ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\u0004¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\u00002\u0006\u0010+\u001a\u00020\u00042\b\b\u0002\u0010,\u001a\u00020\u0004¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u0000¢\u0006\u0004\b/\u00100J¯\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b1\u00102J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b6\u0010\u001dJ\u001a\u00108\u001a\u00020\u00062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b/\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010=\u001a\u0004\b>\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010C\u001a\u0004\bD\u0010ER\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010=\u001a\u0004\bF\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010@\u001a\u0004\bG\u0010BR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b$\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u001d\u0010\u0013\u001a\u00020\u00128\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0017\u0010\u0014\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010=\u001a\u0004\bV\u0010\u001dR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\bW\u0010\u001dR\u0017\u0010\u0016\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bF\u0010@\u001a\u0004\bX\u0010BR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bW\u0010Y\u001a\u0004\bR\u0010ZR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\bV\u0010[\u001a\u0004\bN\u0010\\\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006]"}, d2 = {"Lf8/m1;", "", "Landroid/content/Context;", "context", "", "appWidgetId", "", "isRtl", "Lf8/l0;", "layoutConfiguration", "itemPosition", "isLazyCollectionDescendant", "Ljava/util/concurrent/atomic/AtomicInteger;", "lastViewId", "Lf8/k0;", "parentContext", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isBackgroundSpecified", "Ll6/l;", "layoutSize", "layoutCollectionViewId", "layoutCollectionItemId", "canUseSelectableGroup", "actionTargetId", "Landroid/content/ComponentName;", "actionBroadcastReceiver", "<init>", "(Landroid/content/Context;IZLf8/l0;IZLjava/util/concurrent/atomic/AtomicInteger;Lf8/k0;Ljava/util/concurrent/atomic/AtomicBoolean;JIIZLjava/lang/Integer;Landroid/content/ComponentName;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "v", "()I", "parent", "pos", "d", "(Lf8/k0;I)Lf8/m1;", "Lf8/z0;", "root", "g", "(Lf8/z0;)Lf8/m1;", "h", "(Lf8/z0;J)Lf8/m1;", "viewId", "e", "(I)Lf8/m1;", "itemId", "newViewId", "f", "(II)Lf8/m1;", "a", "()Lf8/m1;", "b", "(Landroid/content/Context;IZLf8/l0;IZLjava/util/concurrent/atomic/AtomicInteger;Lf8/k0;Ljava/util/concurrent/atomic/AtomicBoolean;JIIZLjava/lang/Integer;Landroid/content/ComponentName;)Lf8/m1;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Landroid/content/Context;", "l", "()Landroid/content/Context;", "I", "k", "c", "Z", "u", "()Z", "Lf8/l0;", "p", "()Lf8/l0;", "m", "t", "Ljava/util/concurrent/atomic/AtomicInteger;", "getLastViewId", "()Ljava/util/concurrent/atomic/AtomicInteger;", "Lf8/k0;", "r", "()Lf8/k0;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "s", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "j", "J", "q", "()J", "o", "n", "getCanUseSelectableGroup", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Landroid/content/ComponentName;", "()Landroid/content/ComponentName;", "glance-appwidget_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TranslationContext {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int appWidgetId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isRtl;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final C1933l0 layoutConfiguration;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final int itemPosition;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLazyCollectionDescendant;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final AtomicInteger lastViewId;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final InsertedViewInfo parentContext;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final AtomicBoolean isBackgroundSpecified;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final long layoutSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final int layoutCollectionViewId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final int layoutCollectionItemId;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean canUseSelectableGroup;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final Integer actionTargetId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final ComponentName actionBroadcastReceiver;

    public /* synthetic */ TranslationContext(Context context, int i11, boolean z11, C1933l0 c1933l0, int i12, boolean z12, AtomicInteger atomicInteger, InsertedViewInfo insertedViewInfo, AtomicBoolean atomicBoolean, long j11, int i13, int i14, boolean z13, Integer num, ComponentName componentName, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i11, z11, c1933l0, i12, z12, atomicInteger, insertedViewInfo, atomicBoolean, j11, i13, i14, z13, num, componentName);
    }

    public static /* synthetic */ TranslationContext c(TranslationContext translationContext, Context context, int i11, boolean z11, C1933l0 c1933l0, int i12, boolean z12, AtomicInteger atomicInteger, InsertedViewInfo insertedViewInfo, AtomicBoolean atomicBoolean, long j11, int i13, int i14, boolean z13, Integer num, ComponentName componentName, int i15, Object obj) {
        return translationContext.b((i15 & 1) != 0 ? translationContext.context : context, (i15 & 2) != 0 ? translationContext.appWidgetId : i11, (i15 & 4) != 0 ? translationContext.isRtl : z11, (i15 & 8) != 0 ? translationContext.layoutConfiguration : c1933l0, (i15 & 16) != 0 ? translationContext.itemPosition : i12, (i15 & 32) != 0 ? translationContext.isLazyCollectionDescendant : z12, (i15 & 64) != 0 ? translationContext.lastViewId : atomicInteger, (i15 & 128) != 0 ? translationContext.parentContext : insertedViewInfo, (i15 & 256) != 0 ? translationContext.isBackgroundSpecified : atomicBoolean, (i15 & 512) != 0 ? translationContext.layoutSize : j11, (i15 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? translationContext.layoutCollectionViewId : i13, (i15 & 2048) != 0 ? translationContext.layoutCollectionItemId : i14, (i15 & 4096) != 0 ? translationContext.canUseSelectableGroup : z13, (i15 & 8192) != 0 ? translationContext.actionTargetId : num, (i15 & 16384) != 0 ? translationContext.actionBroadcastReceiver : componentName);
    }

    public final TranslationContext a() {
        return c(this, null, 0, false, null, 0, false, null, null, null, 0L, 0, 0, true, null, null, 28671, null);
    }

    public final TranslationContext b(Context context, int appWidgetId, boolean isRtl, C1933l0 layoutConfiguration, int itemPosition, boolean isLazyCollectionDescendant, AtomicInteger lastViewId, InsertedViewInfo parentContext, AtomicBoolean isBackgroundSpecified, long layoutSize, int layoutCollectionViewId, int layoutCollectionItemId, boolean canUseSelectableGroup, Integer actionTargetId, ComponentName actionBroadcastReceiver) {
        return new TranslationContext(context, appWidgetId, isRtl, layoutConfiguration, itemPosition, isLazyCollectionDescendant, lastViewId, parentContext, isBackgroundSpecified, layoutSize, layoutCollectionViewId, layoutCollectionItemId, canUseSelectableGroup, actionTargetId, actionBroadcastReceiver, null);
    }

    public final TranslationContext d(InsertedViewInfo parent, int pos) {
        return c(this, null, 0, false, null, pos, false, null, parent, null, 0L, 0, 0, false, null, null, 32623, null);
    }

    public final TranslationContext e(int viewId) {
        return c(this, null, 0, false, null, 0, true, null, null, null, 0L, viewId, 0, false, null, null, 31711, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TranslationContext)) {
            return false;
        }
        TranslationContext translationContext = (TranslationContext) other;
        return s.e(this.context, translationContext.context) && this.appWidgetId == translationContext.appWidgetId && this.isRtl == translationContext.isRtl && s.e(this.layoutConfiguration, translationContext.layoutConfiguration) && this.itemPosition == translationContext.itemPosition && this.isLazyCollectionDescendant == translationContext.isLazyCollectionDescendant && s.e(this.lastViewId, translationContext.lastViewId) && s.e(this.parentContext, translationContext.parentContext) && s.e(this.isBackgroundSpecified, translationContext.isBackgroundSpecified) && l.h(this.layoutSize, translationContext.layoutSize) && this.layoutCollectionViewId == translationContext.layoutCollectionViewId && this.layoutCollectionItemId == translationContext.layoutCollectionItemId && this.canUseSelectableGroup == translationContext.canUseSelectableGroup && s.e(this.actionTargetId, translationContext.actionTargetId) && s.e(this.actionBroadcastReceiver, translationContext.actionBroadcastReceiver);
    }

    public final TranslationContext f(int itemId, int newViewId) {
        return c(this, null, 0, false, null, 0, false, new AtomicInteger(newViewId), null, null, 0L, itemId, 0, false, null, null, 31679, null);
    }

    public final TranslationContext g(RemoteViewsInfo root) {
        return c(d(root.getView(), 0), null, 0, false, null, 0, false, new AtomicInteger(1), null, new AtomicBoolean(false), 0L, 0, 0, false, null, null, 32447, null);
    }

    public final TranslationContext h(RemoteViewsInfo root, long layoutSize) {
        return c(d(root.getView(), 0), null, 0, false, null, 0, false, new AtomicInteger(1), null, new AtomicBoolean(false), layoutSize, 0, 0, false, null, null, 31935, null);
    }

    public int hashCode() {
        int iHashCode = ((((this.context.hashCode() * 31) + Integer.hashCode(this.appWidgetId)) * 31) + Boolean.hashCode(this.isRtl)) * 31;
        C1933l0 c1933l0 = this.layoutConfiguration;
        int iHashCode2 = (((((((((((((((((((iHashCode + (c1933l0 == null ? 0 : c1933l0.hashCode())) * 31) + Integer.hashCode(this.itemPosition)) * 31) + Boolean.hashCode(this.isLazyCollectionDescendant)) * 31) + this.lastViewId.hashCode()) * 31) + this.parentContext.hashCode()) * 31) + this.isBackgroundSpecified.hashCode()) * 31) + l.k(this.layoutSize)) * 31) + Integer.hashCode(this.layoutCollectionViewId)) * 31) + Integer.hashCode(this.layoutCollectionItemId)) * 31) + Boolean.hashCode(this.canUseSelectableGroup)) * 31;
        Integer num = this.actionTargetId;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ComponentName componentName = this.actionBroadcastReceiver;
        return iHashCode3 + (componentName != null ? componentName.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final ComponentName getActionBroadcastReceiver() {
        return this.actionBroadcastReceiver;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Integer getActionTargetId() {
        return this.actionTargetId;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final int getAppWidgetId() {
        return this.appWidgetId;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getItemPosition() {
        return this.itemPosition;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getLayoutCollectionItemId() {
        return this.layoutCollectionItemId;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final int getLayoutCollectionViewId() {
        return this.layoutCollectionViewId;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final C1933l0 getLayoutConfiguration() {
        return this.layoutConfiguration;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final long getLayoutSize() {
        return this.layoutSize;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final InsertedViewInfo getParentContext() {
        return this.parentContext;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final AtomicBoolean getIsBackgroundSpecified() {
        return this.isBackgroundSpecified;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsLazyCollectionDescendant() {
        return this.isLazyCollectionDescendant;
    }

    public String toString() {
        return "TranslationContext(context=" + this.context + ", appWidgetId=" + this.appWidgetId + ", isRtl=" + this.isRtl + ", layoutConfiguration=" + this.layoutConfiguration + ", itemPosition=" + this.itemPosition + ", isLazyCollectionDescendant=" + this.isLazyCollectionDescendant + ", lastViewId=" + this.lastViewId + ", parentContext=" + this.parentContext + ", isBackgroundSpecified=" + this.isBackgroundSpecified + ", layoutSize=" + ((Object) l.l(this.layoutSize)) + ", layoutCollectionViewId=" + this.layoutCollectionViewId + ", layoutCollectionItemId=" + this.layoutCollectionItemId + ", canUseSelectableGroup=" + this.canUseSelectableGroup + ", actionTargetId=" + this.actionTargetId + ", actionBroadcastReceiver=" + this.actionBroadcastReceiver + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsRtl() {
        return this.isRtl;
    }

    public final int v() {
        return this.lastViewId.incrementAndGet();
    }

    private TranslationContext(Context context, int i11, boolean z11, C1933l0 c1933l0, int i12, boolean z12, AtomicInteger atomicInteger, InsertedViewInfo insertedViewInfo, AtomicBoolean atomicBoolean, long j11, int i13, int i14, boolean z13, Integer num, ComponentName componentName) {
        this.context = context;
        this.appWidgetId = i11;
        this.isRtl = z11;
        this.layoutConfiguration = c1933l0;
        this.itemPosition = i12;
        this.isLazyCollectionDescendant = z12;
        this.lastViewId = atomicInteger;
        this.parentContext = insertedViewInfo;
        this.isBackgroundSpecified = atomicBoolean;
        this.layoutSize = j11;
        this.layoutCollectionViewId = i13;
        this.layoutCollectionItemId = i14;
        this.canUseSelectableGroup = z13;
        this.actionTargetId = num;
        this.actionBroadcastReceiver = componentName;
    }

    public /* synthetic */ TranslationContext(Context context, int i11, boolean z11, C1933l0 c1933l0, int i12, boolean z12, AtomicInteger atomicInteger, InsertedViewInfo insertedViewInfo, AtomicBoolean atomicBoolean, long j11, int i13, int i14, boolean z13, Integer num, ComponentName componentName, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, i11, z11, c1933l0, i12, (i15 & 32) != 0 ? false : z12, (i15 & 64) != 0 ? new AtomicInteger(1) : atomicInteger, (i15 & 128) != 0 ? new InsertedViewInfo(0, 0, null, 7, null) : insertedViewInfo, (i15 & 256) != 0 ? new AtomicBoolean(false) : atomicBoolean, (i15 & 512) != 0 ? l.INSTANCE.b() : j11, (i15 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? -1 : i13, (i15 & 2048) != 0 ? -1 : i14, (i15 & 4096) != 0 ? false : z13, (i15 & 8192) != 0 ? null : num, (i15 & 16384) != 0 ? null : componentName, null);
    }
}

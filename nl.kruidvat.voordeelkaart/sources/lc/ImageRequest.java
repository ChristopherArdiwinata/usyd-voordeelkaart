package lc;

import ac.k;
import android.content.Context;
import cc.j;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import gc.d;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.r0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.u0;
import sc.g0;
import wb.Extras;

/* JADX INFO: renamed from: lc.f, reason: from toString */
/* JADX INFO: compiled from: ImageRequest.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bD\u0018\u00002\u00020\u0001:\u0004HE76Bµ\u0002\b\u0002\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u001c\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u0011\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001d\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b7\u00105J\u001d\u00109\u001a\u0002082\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0007¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\nH\u0016¢\u0006\u0004\bB\u0010CR\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b6\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010\u0005\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b7\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bE\u0010J\u001a\u0004\bK\u0010LR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bH\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010CR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\f8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\bW\u0010Q\u001a\u0004\bX\u0010CR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\R-\u0010\u0014\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0013\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\bX\u0010]\u001a\u0004\b^\u0010_R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bS\u0010bR\u0017\u0010\u0018\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u0017\u0010\u0019\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\bg\u0010d\u001a\u0004\bg\u0010fR\u0017\u0010\u001a\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b^\u0010d\u001a\u0004\bP\u0010fR\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b[\u0010h\u001a\u0004\bi\u0010jR\u0017\u0010\u001d\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\be\u0010h\u001a\u0004\b`\u0010jR\u0017\u0010\u001e\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\bN\u0010h\u001a\u0004\bk\u0010jR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bR\u0010l\u001a\u0004\bm\u0010nR%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bU\u0010o\u001a\u0004\bp\u0010qR%\u0010$\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bi\u0010o\u001a\u0004\br\u0010qR%\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0006¢\u0006\f\n\u0004\bk\u0010o\u001a\u0004\bs\u0010qR\u0017\u0010'\u001a\u00020&8\u0006¢\u0006\f\n\u0004\bm\u0010t\u001a\u0004\bu\u0010vR\u0017\u0010)\u001a\u00020(8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\by\u0010{\u001a\u0004\bw\u0010|R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\bu\u0010}\u001a\u0004\bc\u0010~R\u0018\u0010/\u001a\u00020.8\u0006¢\u0006\r\n\u0004\bK\u0010\u007f\u001a\u0005\bY\u0010\u0080\u0001R\u0019\u00101\u001a\u0002008\u0006¢\u0006\u000e\n\u0005\b9\u0010\u0081\u0001\u001a\u0005\bW\u0010\u0082\u0001¨\u0006\u0083\u0001"}, d2 = {"Llc/f;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "data", "Lpc/a;", "target", "Llc/f$d;", "listener", "", "memoryCacheKey", "", "memoryCacheKeyExtras", "diskCacheKey", "Ljf0/k;", "fileSystem", "Ll30/s;", "Lcc/j$a;", "Lg40/d;", "fetcherFactory", "Lac/k$a;", "decoderFactory", "Lp30/h;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Llc/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lgc/d$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "Lwb/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lmc/i;", "sizeResolver", "Lmc/f;", "scale", "Lmc/c;", "precision", "Lwb/l;", "extras", "Llc/f$c;", "defined", "Llc/f$b;", "defaults", "<init>", "(Landroid/content/Context;Ljava/lang/Object;Lpc/a;Llc/f$d;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljf0/k;Ll30/s;Lac/k$a;Lp30/h;Lp30/h;Lp30/h;Llc/c;Llc/c;Llc/c;Lgc/d$b;Lz30/l;Lz30/l;Lz30/l;Lmc/i;Lmc/f;Lmc/c;Lwb/l;Llc/f$c;Llc/f$b;)V", "B", "()Lwb/n;", "a", "b", "Llc/f$a;", "z", "(Landroid/content/Context;)Llc/f$a;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Landroid/content/Context;", "c", "()Landroid/content/Context;", "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "Lpc/a;", "y", "()Lpc/a;", "Llc/f$d;", "p", "()Llc/f$d;", "e", "Ljava/lang/String;", "q", "f", "Ljava/util/Map;", "r", "()Ljava/util/Map;", "g", "i", "h", "Ljf0/k;", "n", "()Ljf0/k;", "Ll30/s;", "m", "()Ll30/s;", "j", "Lac/k$a;", "()Lac/k$a;", "k", "Lp30/h;", "o", "()Lp30/h;", "l", "Llc/c;", "s", "()Llc/c;", "t", "Lgc/d$b;", "u", "()Lgc/d$b;", "Lz30/l;", "getPlaceholderFactory", "()Lz30/l;", "getErrorFactory", "getFallbackFactory", "Lmc/i;", "x", "()Lmc/i;", "v", "Lmc/f;", "w", "()Lmc/f;", "Lmc/c;", "()Lmc/c;", "Lwb/l;", "()Lwb/l;", "Llc/f$c;", "()Llc/f$c;", "Llc/f$b;", "()Llc/f$b;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ImageRequest {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final Object data;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final pc.a target;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final d listener;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String memoryCacheKey;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Map<String, String> memoryCacheKeyExtras;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final String diskCacheKey;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final jf0.k fileSystem;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final l30.s<j.a<?>, g40.d<?>> fetcherFactory;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final k.a decoderFactory;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final p30.h interceptorCoroutineContext;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final p30.h fetcherCoroutineContext;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final p30.h decoderCoroutineContext;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final c memoryCachePolicy;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final c diskCachePolicy;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final c networkCachePolicy;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final d.Key placeholderMemoryCacheKey;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.l<ImageRequest, wb.n> placeholderFactory;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.l<ImageRequest, wb.n> errorFactory;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final z30.l<ImageRequest, wb.n> fallbackFactory;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final mc.i sizeResolver;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final mc.f scale;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final mc.c precision;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final Extras extras;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final Defined defined;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private final Defaults defaults;

    /* JADX INFO: renamed from: lc.f$c, reason: from toString */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\u0018\u00002\u00020\u0001B³\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b,\u0010)\u001a\u0004\b-\u0010+R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b.\u0010)\u001a\u0004\b$\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010/\u001a\u0004\b(\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b2\u00101R'\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b0\u00103\u001a\u0004\b4\u00105R'\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b,\u00105R'\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b.\u00105R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b8\u0010=\u001a\u0004\b6\u0010>¨\u0006?"}, d2 = {"Llc/f$c;", "", "Ljf0/k;", "fileSystem", "Lp30/h;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Llc/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Llc/f;", "Lwb/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lmc/i;", "sizeResolver", "Lmc/f;", "scale", "Lmc/c;", "precision", "<init>", "(Ljf0/k;Lp30/h;Lp30/h;Lp30/h;Llc/c;Llc/c;Llc/c;Lz30/l;Lz30/l;Lz30/l;Lmc/i;Lmc/f;Lmc/c;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljf0/k;", "f", "()Ljf0/k;", "b", "Lp30/h;", "g", "()Lp30/h;", "c", "e", "d", "Llc/c;", "h", "()Llc/c;", "i", "Lz30/l;", "j", "()Lz30/l;", "k", "Lmc/i;", "m", "()Lmc/i;", "l", "Lmc/f;", "()Lmc/f;", "Lmc/c;", "()Lmc/c;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Defined {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final jf0.k fileSystem;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final p30.h interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final p30.h fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final p30.h decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.l<ImageRequest, wb.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.l<ImageRequest, wb.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.l<ImageRequest, wb.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
        private final mc.i sizeResolver;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
        private final mc.f scale;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
        private final mc.c precision;

        /* JADX WARN: Multi-variable type inference failed */
        public Defined(jf0.k kVar, p30.h hVar, p30.h hVar2, p30.h hVar3, c cVar, c cVar2, c cVar3, z30.l<? super ImageRequest, ? extends wb.n> lVar, z30.l<? super ImageRequest, ? extends wb.n> lVar2, z30.l<? super ImageRequest, ? extends wb.n> lVar3, mc.i iVar, mc.f fVar, mc.c cVar4) {
            this.fileSystem = kVar;
            this.interceptorCoroutineContext = hVar;
            this.fetcherCoroutineContext = hVar2;
            this.decoderCoroutineContext = hVar3;
            this.memoryCachePolicy = cVar;
            this.diskCachePolicy = cVar2;
            this.networkCachePolicy = cVar3;
            this.placeholderFactory = lVar;
            this.errorFactory = lVar2;
            this.fallbackFactory = lVar3;
            this.sizeResolver = iVar;
            this.scale = fVar;
            this.precision = cVar4;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final p30.h getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        public final z30.l<ImageRequest, wb.n> c() {
            return this.errorFactory;
        }

        public final z30.l<ImageRequest, wb.n> d() {
            return this.fallbackFactory;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final p30.h getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defined)) {
                return false;
            }
            Defined defined = (Defined) other;
            return kotlin.jvm.internal.s.e(this.fileSystem, defined.fileSystem) && kotlin.jvm.internal.s.e(this.interceptorCoroutineContext, defined.interceptorCoroutineContext) && kotlin.jvm.internal.s.e(this.fetcherCoroutineContext, defined.fetcherCoroutineContext) && kotlin.jvm.internal.s.e(this.decoderCoroutineContext, defined.decoderCoroutineContext) && this.memoryCachePolicy == defined.memoryCachePolicy && this.diskCachePolicy == defined.diskCachePolicy && this.networkCachePolicy == defined.networkCachePolicy && kotlin.jvm.internal.s.e(this.placeholderFactory, defined.placeholderFactory) && kotlin.jvm.internal.s.e(this.errorFactory, defined.errorFactory) && kotlin.jvm.internal.s.e(this.fallbackFactory, defined.fallbackFactory) && kotlin.jvm.internal.s.e(this.sizeResolver, defined.sizeResolver) && this.scale == defined.scale && this.precision == defined.precision;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final jf0.k getFileSystem() {
            return this.fileSystem;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final p30.h getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        public int hashCode() {
            jf0.k kVar = this.fileSystem;
            int iHashCode = (kVar == null ? 0 : kVar.hashCode()) * 31;
            p30.h hVar = this.interceptorCoroutineContext;
            int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
            p30.h hVar2 = this.fetcherCoroutineContext;
            int iHashCode3 = (iHashCode2 + (hVar2 == null ? 0 : hVar2.hashCode())) * 31;
            p30.h hVar3 = this.decoderCoroutineContext;
            int iHashCode4 = (iHashCode3 + (hVar3 == null ? 0 : hVar3.hashCode())) * 31;
            c cVar = this.memoryCachePolicy;
            int iHashCode5 = (iHashCode4 + (cVar == null ? 0 : cVar.hashCode())) * 31;
            c cVar2 = this.diskCachePolicy;
            int iHashCode6 = (iHashCode5 + (cVar2 == null ? 0 : cVar2.hashCode())) * 31;
            c cVar3 = this.networkCachePolicy;
            int iHashCode7 = (iHashCode6 + (cVar3 == null ? 0 : cVar3.hashCode())) * 31;
            z30.l<ImageRequest, wb.n> lVar = this.placeholderFactory;
            int iHashCode8 = (iHashCode7 + (lVar == null ? 0 : lVar.hashCode())) * 31;
            z30.l<ImageRequest, wb.n> lVar2 = this.errorFactory;
            int iHashCode9 = (iHashCode8 + (lVar2 == null ? 0 : lVar2.hashCode())) * 31;
            z30.l<ImageRequest, wb.n> lVar3 = this.fallbackFactory;
            int iHashCode10 = (iHashCode9 + (lVar3 == null ? 0 : lVar3.hashCode())) * 31;
            mc.i iVar = this.sizeResolver;
            int iHashCode11 = (iHashCode10 + (iVar == null ? 0 : iVar.hashCode())) * 31;
            mc.f fVar = this.scale;
            int iHashCode12 = (iHashCode11 + (fVar == null ? 0 : fVar.hashCode())) * 31;
            mc.c cVar4 = this.precision;
            return iHashCode12 + (cVar4 != null ? cVar4.hashCode() : 0);
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        public final z30.l<ImageRequest, wb.n> j() {
            return this.placeholderFactory;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final mc.c getPrecision() {
            return this.precision;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final mc.f getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final mc.i getSizeResolver() {
            return this.sizeResolver;
        }

        public String toString() {
            return "Defined(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ')';
        }
    }

    public /* synthetic */ ImageRequest(Context context, Object obj, pc.a aVar, d dVar, String str, Map map, String str2, jf0.k kVar, l30.s sVar, k.a aVar2, p30.h hVar, p30.h hVar2, p30.h hVar3, c cVar, c cVar2, c cVar3, d.Key key, z30.l lVar, z30.l lVar2, z30.l lVar3, mc.i iVar, mc.f fVar, mc.c cVar4, Extras lVar4, Defined defined, Defaults defaults, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, obj, aVar, dVar, str, map, str2, kVar, sVar, aVar2, hVar, hVar2, hVar3, cVar, cVar2, cVar3, key, lVar, lVar2, lVar3, iVar, fVar, cVar4, lVar4, defined, defaults);
    }

    public static /* synthetic */ a A(ImageRequest imageRequest, Context context, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            context = imageRequest.context;
        }
        return imageRequest.z(context);
    }

    public final wb.n B() {
        wb.n nVarInvoke = this.placeholderFactory.invoke(this);
        return nVarInvoke == null ? this.defaults.m().invoke(this) : nVarInvoke;
    }

    public final wb.n a() {
        wb.n nVarInvoke = this.errorFactory.invoke(this);
        return nVarInvoke == null ? this.defaults.e().invoke(this) : nVarInvoke;
    }

    public final wb.n b() {
        wb.n nVarInvoke = this.fallbackFactory.invoke(this);
        return nVarInvoke == null ? this.defaults.g().invoke(this) : nVarInvoke;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Object getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final p30.h getDecoderCoroutineContext() {
        return this.decoderCoroutineContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageRequest)) {
            return false;
        }
        ImageRequest imageRequest = (ImageRequest) other;
        return kotlin.jvm.internal.s.e(this.context, imageRequest.context) && kotlin.jvm.internal.s.e(this.data, imageRequest.data) && kotlin.jvm.internal.s.e(this.target, imageRequest.target) && kotlin.jvm.internal.s.e(this.listener, imageRequest.listener) && kotlin.jvm.internal.s.e(this.memoryCacheKey, imageRequest.memoryCacheKey) && kotlin.jvm.internal.s.e(this.memoryCacheKeyExtras, imageRequest.memoryCacheKeyExtras) && kotlin.jvm.internal.s.e(this.diskCacheKey, imageRequest.diskCacheKey) && kotlin.jvm.internal.s.e(this.fileSystem, imageRequest.fileSystem) && kotlin.jvm.internal.s.e(this.fetcherFactory, imageRequest.fetcherFactory) && kotlin.jvm.internal.s.e(this.decoderFactory, imageRequest.decoderFactory) && kotlin.jvm.internal.s.e(this.interceptorCoroutineContext, imageRequest.interceptorCoroutineContext) && kotlin.jvm.internal.s.e(this.fetcherCoroutineContext, imageRequest.fetcherCoroutineContext) && kotlin.jvm.internal.s.e(this.decoderCoroutineContext, imageRequest.decoderCoroutineContext) && this.memoryCachePolicy == imageRequest.memoryCachePolicy && this.diskCachePolicy == imageRequest.diskCachePolicy && this.networkCachePolicy == imageRequest.networkCachePolicy && kotlin.jvm.internal.s.e(this.placeholderMemoryCacheKey, imageRequest.placeholderMemoryCacheKey) && kotlin.jvm.internal.s.e(this.placeholderFactory, imageRequest.placeholderFactory) && kotlin.jvm.internal.s.e(this.errorFactory, imageRequest.errorFactory) && kotlin.jvm.internal.s.e(this.fallbackFactory, imageRequest.fallbackFactory) && kotlin.jvm.internal.s.e(this.sizeResolver, imageRequest.sizeResolver) && this.scale == imageRequest.scale && this.precision == imageRequest.precision && kotlin.jvm.internal.s.e(this.extras, imageRequest.extras) && kotlin.jvm.internal.s.e(this.defined, imageRequest.defined) && kotlin.jvm.internal.s.e(this.defaults, imageRequest.defaults);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final k.a getDecoderFactory() {
        return this.decoderFactory;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Defaults getDefaults() {
        return this.defaults;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Defined getDefined() {
        return this.defined;
    }

    public int hashCode() {
        int iHashCode = ((this.context.hashCode() * 31) + this.data.hashCode()) * 31;
        pc.a aVar = this.target;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        d dVar = this.listener;
        int iHashCode3 = (iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str = this.memoryCacheKey;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.memoryCacheKeyExtras.hashCode()) * 31;
        String str2 = this.diskCacheKey;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.fileSystem.hashCode()) * 31;
        l30.s<j.a<?>, g40.d<?>> sVar = this.fetcherFactory;
        int iHashCode6 = (iHashCode5 + (sVar == null ? 0 : sVar.hashCode())) * 31;
        k.a aVar2 = this.decoderFactory;
        int iHashCode7 = (((((((((((((iHashCode6 + (aVar2 == null ? 0 : aVar2.hashCode())) * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31;
        d.Key key = this.placeholderMemoryCacheKey;
        return ((((((((((((((((((iHashCode7 + (key != null ? key.hashCode() : 0)) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode()) * 31) + this.defined.hashCode()) * 31) + this.defaults.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getDiskCacheKey() {
        return this.diskCacheKey;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final c getDiskCachePolicy() {
        return this.diskCachePolicy;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Extras getExtras() {
        return this.extras;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final p30.h getFetcherCoroutineContext() {
        return this.fetcherCoroutineContext;
    }

    public final l30.s<j.a<?>, g40.d<?>> m() {
        return this.fetcherFactory;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final jf0.k getFileSystem() {
        return this.fileSystem;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final p30.h getInterceptorCoroutineContext() {
        return this.interceptorCoroutineContext;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final d getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getMemoryCacheKey() {
        return this.memoryCacheKey;
    }

    public final Map<String, String> r() {
        return this.memoryCacheKeyExtras;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final c getMemoryCachePolicy() {
        return this.memoryCachePolicy;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final c getNetworkCachePolicy() {
        return this.networkCachePolicy;
    }

    public String toString() {
        return "ImageRequest(context=" + this.context + ", data=" + this.data + ", target=" + this.target + ", listener=" + this.listener + ", memoryCacheKey=" + this.memoryCacheKey + ", memoryCacheKeyExtras=" + this.memoryCacheKeyExtras + ", diskCacheKey=" + this.diskCacheKey + ", fileSystem=" + this.fileSystem + ", fetcherFactory=" + this.fetcherFactory + ", decoderFactory=" + this.decoderFactory + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderMemoryCacheKey=" + this.placeholderMemoryCacheKey + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ", defined=" + this.defined + ", defaults=" + this.defaults + ')';
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final d.Key getPlaceholderMemoryCacheKey() {
        return this.placeholderMemoryCacheKey;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final mc.c getPrecision() {
        return this.precision;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final mc.f getScale() {
        return this.scale;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final mc.i getSizeResolver() {
        return this.sizeResolver;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final pc.a getTarget() {
        return this.target;
    }

    public final a z(Context context) {
        return new a(this, context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ImageRequest(Context context, Object obj, pc.a aVar, d dVar, String str, Map<String, String> map, String str2, jf0.k kVar, l30.s<? extends j.a<?>, ? extends g40.d<?>> sVar, k.a aVar2, p30.h hVar, p30.h hVar2, p30.h hVar3, c cVar, c cVar2, c cVar3, d.Key key, z30.l<? super ImageRequest, ? extends wb.n> lVar, z30.l<? super ImageRequest, ? extends wb.n> lVar2, z30.l<? super ImageRequest, ? extends wb.n> lVar3, mc.i iVar, mc.f fVar, mc.c cVar4, Extras lVar4, Defined defined, Defaults defaults) {
        this.context = context;
        this.data = obj;
        this.target = aVar;
        this.listener = dVar;
        this.memoryCacheKey = str;
        this.memoryCacheKeyExtras = map;
        this.diskCacheKey = str2;
        this.fileSystem = kVar;
        this.fetcherFactory = sVar;
        this.decoderFactory = aVar2;
        this.interceptorCoroutineContext = hVar;
        this.fetcherCoroutineContext = hVar2;
        this.decoderCoroutineContext = hVar3;
        this.memoryCachePolicy = cVar;
        this.diskCachePolicy = cVar2;
        this.networkCachePolicy = cVar3;
        this.placeholderMemoryCacheKey = key;
        this.placeholderFactory = lVar;
        this.errorFactory = lVar2;
        this.fallbackFactory = lVar3;
        this.sizeResolver = iVar;
        this.scale = fVar;
        this.precision = cVar4;
        this.extras = lVar4;
        this.defined = defined;
        this.defaults = defaults;
    }

    /* JADX INFO: renamed from: lc.f$b, reason: from toString */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\u0018\u0000 @2\u00020\u0001:\u0001\u001cB½\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJÃ\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b0\u0010.R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b6\u00103\u001a\u0004\b1\u00105R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R%\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b:\u0010;R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b)\u00109\u001a\u0004\b2\u0010;R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\f8\u0006¢\u0006\f\n\u0004\b-\u00109\u001a\u0004\b7\u0010;R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b4\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b8\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b:\u0010B\u001a\u0004\bC\u0010DR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\bC\u0010E\u001a\u0004\b6\u0010F¨\u0006G"}, d2 = {"Llc/f$b;", "", "Ljf0/k;", "fileSystem", "Lp30/h;", "interceptorCoroutineContext", "fetcherCoroutineContext", "decoderCoroutineContext", "Llc/c;", "memoryCachePolicy", "diskCachePolicy", "networkCachePolicy", "Lkotlin/Function1;", "Llc/f;", "Lwb/n;", "placeholderFactory", "errorFactory", "fallbackFactory", "Lmc/i;", "sizeResolver", "Lmc/f;", "scale", "Lmc/c;", "precision", "Lwb/l;", "extras", "<init>", "(Ljf0/k;Lp30/h;Lp30/h;Lp30/h;Llc/c;Llc/c;Llc/c;Lz30/l;Lz30/l;Lz30/l;Lmc/i;Lmc/f;Lmc/c;Lwb/l;)V", "a", "(Ljf0/k;Lp30/h;Lp30/h;Lp30/h;Llc/c;Llc/c;Llc/c;Lz30/l;Lz30/l;Lz30/l;Lmc/i;Lmc/f;Lmc/c;Lwb/l;)Llc/f$b;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljf0/k;", "i", "()Ljf0/k;", "b", "Lp30/h;", "j", "()Lp30/h;", "c", "h", "d", "e", "Llc/c;", "k", "()Llc/c;", "f", "g", "l", "Lz30/l;", "m", "()Lz30/l;", "Lmc/i;", "p", "()Lmc/i;", "Lmc/f;", "o", "()Lmc/f;", "Lmc/c;", "n", "()Lmc/c;", "Lwb/l;", "()Lwb/l;", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Defaults {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final Defaults f47362p = new Defaults(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final jf0.k fileSystem;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final p30.h interceptorCoroutineContext;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        private final p30.h fetcherCoroutineContext;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        private final p30.h decoderCoroutineContext;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        private final c memoryCachePolicy;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        private final c diskCachePolicy;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
        private final c networkCachePolicy;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.l<ImageRequest, wb.n> placeholderFactory;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.l<ImageRequest, wb.n> errorFactory;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
        private final z30.l<ImageRequest, wb.n> fallbackFactory;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
        private final mc.i sizeResolver;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
        private final mc.f scale;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
        private final mc.c precision;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
        private final Extras extras;

        /* JADX WARN: Multi-variable type inference failed */
        public Defaults(jf0.k kVar, p30.h hVar, p30.h hVar2, p30.h hVar3, c cVar, c cVar2, c cVar3, z30.l<? super ImageRequest, ? extends wb.n> lVar, z30.l<? super ImageRequest, ? extends wb.n> lVar2, z30.l<? super ImageRequest, ? extends wb.n> lVar3, mc.i iVar, mc.f fVar, mc.c cVar4, Extras lVar4) {
            this.fileSystem = kVar;
            this.interceptorCoroutineContext = hVar;
            this.fetcherCoroutineContext = hVar2;
            this.decoderCoroutineContext = hVar3;
            this.memoryCachePolicy = cVar;
            this.diskCachePolicy = cVar2;
            this.networkCachePolicy = cVar3;
            this.placeholderFactory = lVar;
            this.errorFactory = lVar2;
            this.fallbackFactory = lVar3;
            this.sizeResolver = iVar;
            this.scale = fVar;
            this.precision = cVar4;
            this.extras = lVar4;
        }

        public final Defaults a(jf0.k fileSystem, p30.h interceptorCoroutineContext, p30.h fetcherCoroutineContext, p30.h decoderCoroutineContext, c memoryCachePolicy, c diskCachePolicy, c networkCachePolicy, z30.l<? super ImageRequest, ? extends wb.n> placeholderFactory, z30.l<? super ImageRequest, ? extends wb.n> errorFactory, z30.l<? super ImageRequest, ? extends wb.n> fallbackFactory, mc.i sizeResolver, mc.f scale, mc.c precision, Extras extras) {
            return new Defaults(fileSystem, interceptorCoroutineContext, fetcherCoroutineContext, decoderCoroutineContext, memoryCachePolicy, diskCachePolicy, networkCachePolicy, placeholderFactory, errorFactory, fallbackFactory, sizeResolver, scale, precision, extras);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final p30.h getDecoderCoroutineContext() {
            return this.decoderCoroutineContext;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final c getDiskCachePolicy() {
            return this.diskCachePolicy;
        }

        public final z30.l<ImageRequest, wb.n> e() {
            return this.errorFactory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Defaults)) {
                return false;
            }
            Defaults defaults = (Defaults) other;
            return kotlin.jvm.internal.s.e(this.fileSystem, defaults.fileSystem) && kotlin.jvm.internal.s.e(this.interceptorCoroutineContext, defaults.interceptorCoroutineContext) && kotlin.jvm.internal.s.e(this.fetcherCoroutineContext, defaults.fetcherCoroutineContext) && kotlin.jvm.internal.s.e(this.decoderCoroutineContext, defaults.decoderCoroutineContext) && this.memoryCachePolicy == defaults.memoryCachePolicy && this.diskCachePolicy == defaults.diskCachePolicy && this.networkCachePolicy == defaults.networkCachePolicy && kotlin.jvm.internal.s.e(this.placeholderFactory, defaults.placeholderFactory) && kotlin.jvm.internal.s.e(this.errorFactory, defaults.errorFactory) && kotlin.jvm.internal.s.e(this.fallbackFactory, defaults.fallbackFactory) && kotlin.jvm.internal.s.e(this.sizeResolver, defaults.sizeResolver) && this.scale == defaults.scale && this.precision == defaults.precision && kotlin.jvm.internal.s.e(this.extras, defaults.extras);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final Extras getExtras() {
            return this.extras;
        }

        public final z30.l<ImageRequest, wb.n> g() {
            return this.fallbackFactory;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final p30.h getFetcherCoroutineContext() {
            return this.fetcherCoroutineContext;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((this.fileSystem.hashCode() * 31) + this.interceptorCoroutineContext.hashCode()) * 31) + this.fetcherCoroutineContext.hashCode()) * 31) + this.decoderCoroutineContext.hashCode()) * 31) + this.memoryCachePolicy.hashCode()) * 31) + this.diskCachePolicy.hashCode()) * 31) + this.networkCachePolicy.hashCode()) * 31) + this.placeholderFactory.hashCode()) * 31) + this.errorFactory.hashCode()) * 31) + this.fallbackFactory.hashCode()) * 31) + this.sizeResolver.hashCode()) * 31) + this.scale.hashCode()) * 31) + this.precision.hashCode()) * 31) + this.extras.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final jf0.k getFileSystem() {
            return this.fileSystem;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final p30.h getInterceptorCoroutineContext() {
            return this.interceptorCoroutineContext;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final c getMemoryCachePolicy() {
            return this.memoryCachePolicy;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final c getNetworkCachePolicy() {
            return this.networkCachePolicy;
        }

        public final z30.l<ImageRequest, wb.n> m() {
            return this.placeholderFactory;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final mc.c getPrecision() {
            return this.precision;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final mc.f getScale() {
            return this.scale;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final mc.i getSizeResolver() {
            return this.sizeResolver;
        }

        public String toString() {
            return "Defaults(fileSystem=" + this.fileSystem + ", interceptorCoroutineContext=" + this.interceptorCoroutineContext + ", fetcherCoroutineContext=" + this.fetcherCoroutineContext + ", decoderCoroutineContext=" + this.decoderCoroutineContext + ", memoryCachePolicy=" + this.memoryCachePolicy + ", diskCachePolicy=" + this.diskCachePolicy + ", networkCachePolicy=" + this.networkCachePolicy + ", placeholderFactory=" + this.placeholderFactory + ", errorFactory=" + this.errorFactory + ", fallbackFactory=" + this.fallbackFactory + ", sizeResolver=" + this.sizeResolver + ", scale=" + this.scale + ", precision=" + this.precision + ", extras=" + this.extras + ')';
        }

        public /* synthetic */ Defaults(jf0.k kVar, p30.h hVar, p30.h hVar2, p30.h hVar3, c cVar, c cVar2, c cVar3, z30.l lVar, z30.l lVar2, z30.l lVar3, mc.i iVar, mc.f fVar, mc.c cVar4, Extras lVar4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? sc.m.a() : kVar, (i11 & 2) != 0 ? p30.i.f60821a : hVar, (i11 & 4) != 0 ? sc.e.a() : hVar2, (i11 & 8) != 0 ? sc.e.a() : hVar3, (i11 & 16) != 0 ? c.ENABLED : cVar, (i11 & 32) != 0 ? c.ENABLED : cVar2, (i11 & 64) != 0 ? c.ENABLED : cVar3, (i11 & 128) != 0 ? g0.k() : lVar, (i11 & 256) != 0 ? g0.k() : lVar2, (i11 & 512) != 0 ? g0.k() : lVar3, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? mc.i.f49707b : iVar, (i11 & 2048) != 0 ? mc.f.FIT : fVar, (i11 & 4096) != 0 ? mc.c.EXACT : cVar4, (i11 & 8192) != 0 ? Extras.f83658c : lVar4);
        }
    }

    /* JADX INFO: renamed from: lc.f$d */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Llc/f$d;", "", "Llc/f;", "request", "Ll30/j0;", "c", "(Llc/f;)V", "b", "Llc/e;", "result", "d", "(Llc/f;Llc/e;)V", "Llc/q;", "a", "(Llc/f;Llc/q;)V", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public interface d {
        default void b(ImageRequest request) {
        }

        default void c(ImageRequest request) {
        }

        default void a(ImageRequest request, SuccessResult result) {
        }

        default void d(ImageRequest request, ErrorResult result) {
        }
    }

    /* JADX INFO: renamed from: lc.f$a */
    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B\u0015\b\u0016\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001f\b\u0017\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\b\u0002\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00002\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010&R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010'R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010(R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010)R\u0018\u0010,\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0016\u00102\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u00101R\u0016\u00103\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010(R\u0018\u00105\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010.R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R,\u0010?\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030;\u0012\b\u0012\u0006\u0012\u0002\b\u00030<\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010F\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010ER\u0018\u0010J\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010ER\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010MR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR&\u0010[\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR&\u0010]\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR&\u0010_\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010X\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u0018\u0010b\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010aR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010h\u001a\u00020\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010(¨\u0006i"}, d2 = {"Llc/f$a;", "", "Landroid/content/Context;", "Lcoil3/PlatformContext;", "context", "<init>", "(Landroid/content/Context;)V", "Llc/f;", "request", "(Llc/f;Landroid/content/Context;)V", "data", "c", "(Ljava/lang/Object;)Llc/f$a;", "Lpc/a;", "target", "h", "(Lpc/a;)Llc/f$a;", "Lp30/h;", "b", "(Lp30/h;)Llc/f$a;", "Lmc/i;", "resolver", "g", "(Lmc/i;)Llc/f$a;", "Lmc/f;", "scale", "f", "(Lmc/f;)Llc/f$a;", "Lmc/c;", "precision", "e", "(Lmc/c;)Llc/f$a;", "Llc/f$b;", "defaults", "d", "(Llc/f$b;)Llc/f$a;", "a", "()Llc/f;", "Landroid/content/Context;", "Llc/f$b;", "Ljava/lang/Object;", "Lpc/a;", "Llc/f$d;", "Llc/f$d;", "listener", "", "Ljava/lang/String;", "memoryCacheKey", "", "Z", "memoryCacheKeyExtrasAreMutable", "lazyMemoryCacheKeyExtras", "i", "diskCacheKey", "Ljf0/k;", "j", "Ljf0/k;", "fileSystem", "Ll30/s;", "Lcc/j$a;", "Lg40/d;", "k", "Ll30/s;", "fetcherFactory", "Lac/k$a;", "l", "Lac/k$a;", "decoderFactory", "m", "Lp30/h;", "interceptorCoroutineContext", "n", "fetcherCoroutineContext", "o", "decoderCoroutineContext", "Llc/c;", "p", "Llc/c;", "memoryCachePolicy", "q", "diskCachePolicy", "r", "networkCachePolicy", "Lgc/d$b;", "s", "Lgc/d$b;", "placeholderMemoryCacheKey", "Lkotlin/Function1;", "Lwb/n;", "t", "Lz30/l;", "placeholderFactory", "u", "errorFactory", "v", "fallbackFactory", "w", "Lmc/i;", "sizeResolver", "x", "Lmc/f;", "y", "Lmc/c;", "z", "lazyExtras", "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Context context;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private Defaults defaults;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private Object data;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private pc.a target;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private d listener;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private String memoryCacheKey;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private boolean memoryCacheKeyExtrasAreMutable;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private Object lazyMemoryCacheKeyExtras;

        /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
        private String diskCacheKey;

        /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
        private jf0.k fileSystem;

        /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
        private l30.s<? extends j.a<?>, ? extends g40.d<?>> fetcherFactory;

        /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
        private k.a decoderFactory;

        /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
        private p30.h interceptorCoroutineContext;

        /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
        private p30.h fetcherCoroutineContext;

        /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
        private p30.h decoderCoroutineContext;

        /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
        private c memoryCachePolicy;

        /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
        private c diskCachePolicy;

        /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
        private c networkCachePolicy;

        /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
        private d.Key placeholderMemoryCacheKey;

        /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
        private z30.l<? super ImageRequest, ? extends wb.n> placeholderFactory;

        /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
        private z30.l<? super ImageRequest, ? extends wb.n> errorFactory;

        /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
        private z30.l<? super ImageRequest, ? extends wb.n> fallbackFactory;

        /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
        private mc.i sizeResolver;

        /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
        private mc.f scale;

        /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
        private mc.c precision;

        /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
        private Object lazyExtras;

        public a(Context context) {
            this.context = context;
            this.defaults = Defaults.f47362p;
            this.data = null;
            this.target = null;
            this.listener = null;
            this.memoryCacheKey = null;
            this.lazyMemoryCacheKeyExtras = r0.i();
            this.diskCacheKey = null;
            this.fileSystem = null;
            this.fetcherFactory = null;
            this.decoderFactory = null;
            this.interceptorCoroutineContext = null;
            this.fetcherCoroutineContext = null;
            this.decoderCoroutineContext = null;
            this.memoryCachePolicy = null;
            this.diskCachePolicy = null;
            this.networkCachePolicy = null;
            this.placeholderMemoryCacheKey = null;
            this.placeholderFactory = g0.k();
            this.errorFactory = g0.k();
            this.fallbackFactory = g0.k();
            this.sizeResolver = null;
            this.scale = null;
            this.precision = null;
            this.lazyExtras = Extras.f83658c;
        }

        public final ImageRequest a() {
            Map mapD;
            Extras lVarA;
            Context context = this.context;
            Object obj = this.data;
            if (obj == null) {
                obj = k.f47403a;
            }
            Object obj2 = obj;
            pc.a aVar = this.target;
            d dVar = this.listener;
            String str = this.memoryCacheKey;
            Object obj3 = this.lazyMemoryCacheKeyExtras;
            if (kotlin.jvm.internal.s.e(obj3, Boolean.valueOf(this.memoryCacheKeyExtrasAreMutable))) {
                kotlin.jvm.internal.s.g(obj3, "null cannot be cast to non-null type kotlin.collections.MutableMap<*, *>");
                mapD = sc.c.d(u0.d(obj3));
            } else {
                if (!(obj3 instanceof Map)) {
                    throw new AssertionError();
                }
                mapD = (Map) obj3;
            }
            Map map = mapD;
            kotlin.jvm.internal.s.g(map, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
            String str2 = this.diskCacheKey;
            jf0.k fileSystem = this.fileSystem;
            if (fileSystem == null) {
                fileSystem = this.defaults.getFileSystem();
            }
            jf0.k kVar = fileSystem;
            l30.s<? extends j.a<?>, ? extends g40.d<?>> sVar = this.fetcherFactory;
            k.a aVar2 = this.decoderFactory;
            c memoryCachePolicy = this.memoryCachePolicy;
            if (memoryCachePolicy == null) {
                memoryCachePolicy = this.defaults.getMemoryCachePolicy();
            }
            c cVar = memoryCachePolicy;
            c diskCachePolicy = this.diskCachePolicy;
            if (diskCachePolicy == null) {
                diskCachePolicy = this.defaults.getDiskCachePolicy();
            }
            c cVar2 = diskCachePolicy;
            c networkCachePolicy = this.networkCachePolicy;
            if (networkCachePolicy == null) {
                networkCachePolicy = this.defaults.getNetworkCachePolicy();
            }
            c cVar3 = networkCachePolicy;
            p30.h interceptorCoroutineContext = this.interceptorCoroutineContext;
            if (interceptorCoroutineContext == null) {
                interceptorCoroutineContext = this.defaults.getInterceptorCoroutineContext();
            }
            p30.h hVar = interceptorCoroutineContext;
            p30.h fetcherCoroutineContext = this.fetcherCoroutineContext;
            if (fetcherCoroutineContext == null) {
                fetcherCoroutineContext = this.defaults.getFetcherCoroutineContext();
            }
            p30.h hVar2 = fetcherCoroutineContext;
            p30.h decoderCoroutineContext = this.decoderCoroutineContext;
            if (decoderCoroutineContext == null) {
                decoderCoroutineContext = this.defaults.getDecoderCoroutineContext();
            }
            p30.h hVar3 = decoderCoroutineContext;
            d.Key key = this.placeholderMemoryCacheKey;
            z30.l lVarM = this.placeholderFactory;
            if (lVarM == null) {
                lVarM = this.defaults.m();
            }
            z30.l lVar = lVarM;
            z30.l lVarE = this.errorFactory;
            if (lVarE == null) {
                lVarE = this.defaults.e();
            }
            z30.l lVar2 = lVarE;
            z30.l lVarG = this.fallbackFactory;
            if (lVarG == null) {
                lVarG = this.defaults.g();
            }
            z30.l lVar3 = lVarG;
            mc.i sizeResolver = this.sizeResolver;
            if (sizeResolver == null) {
                sizeResolver = this.defaults.getSizeResolver();
            }
            mc.i iVar = sizeResolver;
            mc.f scale = this.scale;
            if (scale == null) {
                scale = this.defaults.getScale();
            }
            mc.f fVar = scale;
            mc.c precision = this.precision;
            if (precision == null) {
                precision = this.defaults.getPrecision();
            }
            mc.c cVar4 = precision;
            Object obj4 = this.lazyExtras;
            if (obj4 instanceof Extras.a) {
                lVarA = ((Extras.a) obj4).a();
            } else {
                if (!(obj4 instanceof Extras)) {
                    throw new AssertionError();
                }
                lVarA = (Extras) obj4;
            }
            return new ImageRequest(context, obj2, aVar, dVar, str, map, str2, kVar, sVar, aVar2, hVar, hVar2, hVar3, cVar, cVar2, cVar3, key, lVar, lVar2, lVar3, iVar, fVar, cVar4, lVarA, new Defined(this.fileSystem, this.interceptorCoroutineContext, this.fetcherCoroutineContext, this.decoderCoroutineContext, this.memoryCachePolicy, this.diskCachePolicy, this.networkCachePolicy, this.placeholderFactory, this.errorFactory, this.fallbackFactory, this.sizeResolver, this.scale, this.precision), this.defaults, null);
        }

        public final a b(p30.h context) {
            this.interceptorCoroutineContext = context;
            this.fetcherCoroutineContext = context;
            this.decoderCoroutineContext = context;
            return this;
        }

        public final a c(Object data) {
            this.data = data;
            return this;
        }

        public final a d(Defaults defaults) {
            this.defaults = defaults;
            return this;
        }

        public final a e(mc.c precision) {
            this.precision = precision;
            return this;
        }

        public final a f(mc.f scale) {
            this.scale = scale;
            return this;
        }

        public final a g(mc.i resolver) {
            this.sizeResolver = resolver;
            return this;
        }

        public final a h(pc.a target) {
            this.target = target;
            return this;
        }

        public a(ImageRequest imageRequest, Context context) {
            this.context = context;
            this.defaults = imageRequest.getDefaults();
            this.data = imageRequest.getData();
            this.target = imageRequest.getTarget();
            this.listener = imageRequest.getListener();
            this.memoryCacheKey = imageRequest.getMemoryCacheKey();
            this.lazyMemoryCacheKeyExtras = imageRequest.r();
            this.diskCacheKey = imageRequest.getDiskCacheKey();
            this.fileSystem = imageRequest.getDefined().getFileSystem();
            this.fetcherFactory = imageRequest.m();
            this.decoderFactory = imageRequest.getDecoderFactory();
            this.interceptorCoroutineContext = imageRequest.getDefined().getInterceptorCoroutineContext();
            this.fetcherCoroutineContext = imageRequest.getDefined().getFetcherCoroutineContext();
            this.decoderCoroutineContext = imageRequest.getDefined().getDecoderCoroutineContext();
            this.memoryCachePolicy = imageRequest.getDefined().getMemoryCachePolicy();
            this.diskCachePolicy = imageRequest.getDefined().getDiskCachePolicy();
            this.networkCachePolicy = imageRequest.getDefined().getNetworkCachePolicy();
            this.placeholderMemoryCacheKey = imageRequest.getPlaceholderMemoryCacheKey();
            this.placeholderFactory = imageRequest.getDefined().j();
            this.errorFactory = imageRequest.getDefined().c();
            this.fallbackFactory = imageRequest.getDefined().d();
            this.sizeResolver = imageRequest.getDefined().getSizeResolver();
            this.scale = imageRequest.getDefined().getScale();
            this.precision = imageRequest.getDefined().getPrecision();
            this.lazyExtras = imageRequest.getExtras();
        }
    }
}

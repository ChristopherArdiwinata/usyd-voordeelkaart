package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f2.i0;
import f2.j0;
import f2.k0;
import f2.q0;
import f2.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m20.a;
import z30.p;

/* JADX INFO: renamed from: z3.t4, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\bT\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0001\u0018\u0000 \u0087\u00022\u00020\u0001:\u0002¼\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0007\u0010\bJ3\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010\u0018J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J'\u0010(\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010&\u001a\u00020\t2\u0006\u0010'\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\u001dJ\u001f\u0010+\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b-\u0010\u001bJ\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\b/\u0010\u001dJ\u001f\u00100\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b0\u0010,J\u001f\u00103\u001a\u00020\f2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b3\u00104J'\u00105\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\t2\u0006\u00102\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\tH\u0002¢\u0006\u0004\b5\u0010)J!\u00106\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010:\u001a\u00020\u000f2\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\tH\u0002¢\u0006\u0004\b:\u0010,JG\u0010A\u001a\u00020\f2\u0006\u0010;\u001a\u00020\t2\u0006\u0010.\u001a\u00020\t2&\u0010@\u001a\"\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>\u0018\u00010<j\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>\u0018\u0001`?H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010E\u001a\u00020\u000f2\u0006\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020\t2\u0006\u0010.\u001a\u00020\tH\u0002¢\u0006\u0004\bE\u0010)J\u0017\u0010F\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bI\u0010GJ\u001b\u0010K\u001a\u00020\t*\u00020J2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\bM\u0010GJ\u001b\u0010O\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bO\u0010LJ\u001b\u0010P\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bP\u0010LJ#\u0010Q\u001a\u00020\u000f*\u00020J2\u0006\u0010N\u001a\u00020\t2\u0006\u0010H\u001a\u00020\tH\u0002¢\u0006\u0004\bQ\u0010RJ\u001b\u0010S\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bS\u0010LJ\u001b\u0010T\u001a\u00020\t*\u00020J2\u0006\u0010N\u001a\u00020\tH\u0002¢\u0006\u0004\bT\u0010LJ/\u0010W\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010;\u001a\u00020\t2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bW\u0010XJ'\u0010Z\u001a\u00020\t2\u0006\u0010Y\u001a\u00020\t2\u0006\u0010U\u001a\u00020\t2\u0006\u0010V\u001a\u00020\tH\u0002¢\u0006\u0004\bZ\u0010[J\u001f\u0010\\\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010;\u001a\u00020\tH\u0002¢\u0006\u0004\b\\\u0010\u0015J\u0017\u0010]\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0002¢\u0006\u0004\b]\u0010GJ\u0015\u0010^\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b^\u0010\u0018J\u0015\u0010_\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b_\u0010GJ\u0015\u0010`\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b`\u0010GJ\u0017\u0010a\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\bc\u0010\u0018J\u0015\u0010d\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\bd\u0010\u0018J\u0015\u0010e\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\be\u0010GJ\u0017\u0010f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\bf\u0010bJ\u0015\u0010g\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\bg\u0010\u0018J\u0015\u0010h\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\bh\u0010\u0018J\u001d\u0010i\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0004\bi\u00104J\u0017\u0010j\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\bj\u0010bJ\u0017\u0010k\u001a\u0004\u0018\u00010\u00012\u0006\u0010Y\u001a\u00020=¢\u0006\u0004\bk\u0010lJ\u0015\u0010m\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\bm\u0010GJ\u0015\u0010o\u001a\u00020\u000f2\u0006\u0010n\u001a\u00020\f¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\u000f¢\u0006\u0004\bq\u0010\u001bJ\u0019\u0010r\u001a\u0004\u0018\u00010\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\br\u0010\bJ\u001f\u0010s\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020=2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bs\u0010tJ\u0015\u0010v\u001a\u00020\u000f2\u0006\u0010u\u001a\u00020\t¢\u0006\u0004\bv\u0010\u001dJ\u0017\u0010w\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bw\u0010xJ\r\u0010y\u001a\u00020\u000f¢\u0006\u0004\by\u0010\u001bJ\u0017\u0010z\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bz\u0010xJ\u001f\u0010{\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020=2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b{\u0010tJ\u0017\u0010|\u001a\u00020\u000f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b|\u0010xJ\u001d\u0010}\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b}\u0010\u0015J)\u0010~\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0080\u0001\u001a\u00020\t¢\u0006\u0005\b\u0081\u0001\u0010bJ\u0012\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\"\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u00012\u0006\u0010Y\u001a\u00020=2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J#\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00012\u0007\u0010\u0086\u0001\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001a\u0010\u0089\u0001\u001a\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u0089\u0001\u0010GJ\u001a\u0010\u008a\u0001\u001a\u00020\t2\u0007\u0010\u0086\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\b\u008a\u0001\u0010GJ\u0017\u0010\u008b\u0001\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t¢\u0006\u0005\b\u008b\u0001\u0010GJ\u0018\u0010\u008d\u0001\u001a\u00020\u000f2\u0007\u0010\u008c\u0001\u001a\u00020\t¢\u0006\u0005\b\u008d\u0001\u0010\u001dJ\u0018\u0010\u008e\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020=¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J\u000f\u0010\u0090\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0090\u0001\u0010\u001bJ\u000f\u0010\u0091\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0091\u0001\u0010\u001bJ\u000f\u0010\u0092\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0092\u0001\u0010\u001bJ\u000f\u0010\u0093\u0001\u001a\u00020\u000f¢\u0006\u0005\b\u0093\u0001\u0010\u001bJ\"\u0010\u0095\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\t\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0095\u0001\u00107J!\u0010\u0096\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0005\b\u0096\u0001\u00107J,\u0010\u0097\u0001\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u000f\u0010\u0099\u0001\u001a\u00020\t¢\u0006\u0005\b\u0099\u0001\u0010%J\u0017\u0010\u009a\u0001\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0005\b\u009a\u0001\u0010\u001dJ\u0018\u0010\u009b\u0001\u001a\u00020\u000f2\u0006\u0010Y\u001a\u00020=¢\u0006\u0006\b\u009b\u0001\u0010\u008f\u0001J\u000f\u0010\u009c\u0001\u001a\u00020\t¢\u0006\u0005\b\u009c\u0001\u0010%J\u0010\u0010\u009d\u0001\u001a\u00020\f¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J6\u0010¡\u0001\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\t2\u001c\u0010 \u0001\u001a\u0017\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u000f0\u009f\u0001¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\u0018\u0010¤\u0001\u001a\u00020\u000f2\u0007\u0010£\u0001\u001a\u00020\t¢\u0006\u0005\b¤\u0001\u0010\u001dJ!\u0010¦\u0001\u001a\u00020\f2\u0007\u0010¥\u0001\u001a\u00020=2\u0006\u0010Y\u001a\u00020=¢\u0006\u0006\b¦\u0001\u0010§\u0001J1\u0010ª\u0001\u001a\t\u0012\u0004\u0012\u00020=0©\u00012\u0006\u0010Y\u001a\u00020=2\u0007\u0010£\u0001\u001a\u00020\t2\u0007\u0010¨\u0001\u001a\u00020\u0000¢\u0006\u0006\bª\u0001\u0010«\u0001J2\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020=0©\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\t2\t\b\u0002\u0010¬\u0001\u001a\u00020\f¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J0\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020=0©\u00012\u0007\u0010£\u0001\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\t¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u001a\u0010±\u0001\u001a\u00020=2\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0006\b±\u0001\u0010²\u0001J\u0019\u0010³\u0001\u001a\u00020\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\t¢\u0006\u0005\b³\u0001\u0010\u001dJ\u0018\u0010´\u0001\u001a\u00020\t2\u0006\u0010Y\u001a\u00020=¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0013\u0010·\u0001\u001a\u00030¶\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010¸\u0001J\u001c\u0010¹\u0001\u001a\u0004\u0018\u00010>2\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001c\u0010»\u0001\u001a\u0004\u0018\u00010=2\u0006\u0010\u0016\u001a\u00020\tH\u0000¢\u0006\u0006\b»\u0001\u0010²\u0001R\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010Â\u0001\u001a\u00020J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\"\u0010Æ\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010Ã\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R+\u0010Ë\u0001\u001a\u0014\u0012\u0004\u0012\u00020=0Ç\u0001j\t\u0012\u0004\u0012\u00020=`È\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R8\u0010@\u001a\"\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>\u0018\u00010<j\u0010\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020>\u0018\u0001`?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R#\u0010Ò\u0001\u001a\f\u0012\u0005\u0012\u00030Ï\u0001\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0019\u0010Ô\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÓ\u0001\u0010\u0081\u0001R\u0019\u0010Ö\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010\u0081\u0001R\u0019\u0010Ø\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b×\u0001\u0010\u0081\u0001R\u0019\u0010Ú\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010\u0081\u0001R\u0019\u0010Ü\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010\u0081\u0001R\u0019\u0010Þ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010\u0081\u0001R\u0019\u0010à\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010\u0081\u0001R\u0019\u0010â\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010\u0081\u0001R\u0019\u0010ä\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bã\u0001\u0010\u0081\u0001R\u0018\u0010è\u0001\u001a\u00030å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0018\u0010ê\u0001\u001a\u00030å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bé\u0001\u0010ç\u0001R\u0018\u0010ì\u0001\u001a\u00030å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bë\u0001\u0010ç\u0001R+\u0010ï\u0001\u001a\u0014\u0012\r\u0012\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010í\u0001\u0018\u00010Î\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bî\u0001\u0010Ñ\u0001R(\u0010ò\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bð\u0001\u0010\u0081\u0001\u001a\u0005\bñ\u0001\u0010%R(\u0010õ\u0001\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bó\u0001\u0010\u0081\u0001\u001a\u0005\bô\u0001\u0010%R'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\t8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0006\bö\u0001\u0010\u0081\u0001\u001a\u0005\b÷\u0001\u0010%R)\u0010ú\u0001\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\f8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bù\u0001\u0010\u009e\u0001R\u001b\u0010ý\u0001\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u0015\u0010V\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\bþ\u0001\u0010%R\u0014\u0010\u0080\u0002\u001a\u00020\f8F¢\u0006\b\u001a\u0006\bÿ\u0001\u0010\u009e\u0001R\u0013\u0010\r\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u009e\u0001R\u0014\u0010\u0083\u0002\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0082\u0002\u0010\u009e\u0001R\u0014\u0010\u0085\u0002\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010\u009e\u0001R\u0015\u0010.\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0086\u0002\u0010%¨\u0006\u0088\u0002"}, d2 = {"Lz3/t4;", "", "Lz3/q4;", "table", "<init>", "(Lz3/q4;)V", "value", "P0", "(Ljava/lang/Object;)Ljava/lang/Object;", "", "key", "objectKey", "", "isNode", "aux", "Ll30/j0;", "o1", "(ILjava/lang/Object;ZLjava/lang/Object;)V", "parent", "index", i.f21753n, "(II)I", "group", "M", "(I)Z", i.f21760u, "Q0", "()V", "v1", "(I)V", "Lz3/i3;", "set", "w1", "(ILf2/i0;)V", "G", "X0", "W0", "()I", "endGroup", "firstChild", "W", "(III)V", "D0", "F0", "(II)V", "J", "size", "s0", "t0", "start", "len", "T0", "(II)Z", "U0", "A1", "(ILjava/lang/Object;)V", "previousGapStart", "newGapStart", "t1", "gapStart", "Ljava/util/HashMap;", "Lz3/b;", "Lz3/m1;", "Lkotlin/collections/HashMap;", "sourceInformationMap", "R0", "(IILjava/util/HashMap;)Z", "originalLocation", "newLocation", "A0", "i0", "(I)I", "dataIndex", "Q", "", "M0", "([II)I", "O", "address", i.f21752m, "g1", "x1", "([III)V", "K0", "E", "gapLen", "capacity", "R", "(IIII)I", "anchor", "N", "(III)I", "O0", "N0", "w0", "J0", "j0", "k0", "(I)Ljava/lang/Object;", "x0", "n0", "l0", "h0", "r0", "p0", "q0", "H0", "I0", "(Lz3/b;)Ljava/lang/Object;", "L0", "normalClose", "K", "(Z)V", "V0", "s1", a.f49006c, "(Lz3/b;Ljava/lang/Object;)V", "count", "q1", "u1", "(Ljava/lang/Object;)V", "B1", "y1", "z1", "a1", "h1", "Z0", "(IILjava/lang/Object;)Ljava/lang/Object;", "slotIndex", "I", "b1", "()Ljava/lang/Object;", "f1", "(Lz3/b;I)Ljava/lang/Object;", "groupIndex", "e1", "(II)Ljava/lang/Object;", "j1", "i1", "m0", "amount", "A", "Y0", "(Lz3/b;)V", "d1", "F", "T", "m1", "dataKey", "n1", "p1", "l1", "(ILjava/lang/Object;Ljava/lang/Object;)V", a.f49005b, "U", "V", "c1", "S0", "()Z", "Lkotlin/Function2;", "block", "X", "(ILz30/p;)V", "offset", "C0", "groupAnchor", "o0", "(Lz3/b;Lz3/b;)Z", "writer", "", "G0", "(Lz3/b;ILz3/t4;)Ljava/util/List;", "removeSourceGroup", "B0", "(Lz3/q4;IZ)Ljava/util/List;", "E0", "(ILz3/q4;I)Ljava/util/List;", "B", "(I)Lz3/b;", "y0", "C", "(Lz3/b;)I", "", "toString", "()Ljava/lang/String;", "k1", "(I)Lz3/m1;", "r1", "a", "Lz3/q4;", "g0", "()Lz3/q4;", "b", "[I", "groups", "", "c", "[Ljava/lang/Object;", "slots", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "d", "Ljava/util/ArrayList;", "anchors", "e", "Ljava/util/HashMap;", "Lf2/j0;", "Lf2/k0;", "f", "Lf2/j0;", "calledByMap", "g", "groupGapStart", "h", "groupGapLen", "i", "currentSlot", "j", "currentSlotEnd", "k", "slotsGapStart", "l", "slotsGapLen", "m", "slotsGapOwner", "n", "insertCount", "o", "nodeCount", "Lz3/n1;", "p", "Lz3/n1;", "startStack", "q", "endStack", "r", "nodeCountStack", "Lf2/q0;", "s", "deferredSlotWrites", "t", "c0", "currentGroup", "u", "d0", "currentGroupEnd", "v", "e0", "w", "Z", "closed", "x", "Lf2/i0;", "pendingRecalculateMarks", "Y", "u0", "isGroupEnd", "v0", "b0", "collectingSourceInformation", "a0", "collectingCalledInformation", "f0", "y", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class SlotWriter {

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f91742z = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 table;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int[] groups;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Object[] slots;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private ArrayList<C3796b> anchors;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private HashMap<C3796b, C3875m1> sourceInformationMap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private j0<k0> calledByMap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int groupGapStart;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int groupGapLen;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int currentSlot;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int currentSlotEnd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int slotsGapStart;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int slotsGapLen;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int slotsGapOwner;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int insertCount;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private int nodeCount;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private j0<q0<Object>> deferredSlotWrites;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private int currentGroup;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private int currentGroupEnd;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean closed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private i0 pendingRecalculateMarks;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 startStack = new C3882n1();

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 endStack = new C3882n1();

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 nodeCountStack = new C3882n1();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private int parent = -1;

    /* JADX INFO: renamed from: z3.t4$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SlotTable.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lz3/t4$a;", "", "<init>", "()V", "Lz3/t4;", "fromWriter", "", "fromIndex", "toWriter", "", "updateFromCursor", "updateToCursor", "removeSourceGroup", "", "Lz3/b;", "b", "(Lz3/t4;ILz3/t4;ZZZ)Ljava/util/List;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final List<C3796b> b(SlotWriter fromWriter, int fromIndex, SlotWriter toWriter, boolean updateFromCursor, boolean updateToCursor, boolean removeSourceGroup) {
            boolean zT0;
            List<C3796b> listN;
            int iL0 = fromWriter.l0(fromIndex);
            int i11 = fromIndex + iL0;
            int iO = fromWriter.O(fromIndex);
            int iO2 = fromWriter.O(i11);
            int i12 = iO2 - iO;
            boolean zL = fromWriter.L(fromIndex);
            toWriter.s0(iL0);
            toWriter.t0(i12, toWriter.getCurrentGroup());
            if (fromWriter.groupGapStart < i11) {
                fromWriter.D0(i11);
            }
            if (fromWriter.slotsGapStart < iO2) {
                fromWriter.F0(iO2, i11);
            }
            int[] iArr = toWriter.groups;
            int currentGroup = toWriter.getCurrentGroup();
            int i13 = currentGroup * 5;
            n.l(fromWriter.groups, iArr, i13, fromIndex * 5, i11 * 5);
            Object[] objArr = toWriter.slots;
            int i14 = toWriter.currentSlot;
            System.arraycopy(fromWriter.slots, iO, objArr, i14, i12);
            int parent = toWriter.getParent();
            iArr[i13 + 2] = parent;
            int i15 = currentGroup - fromIndex;
            int i16 = currentGroup + iL0;
            int iP = i14 - toWriter.P(iArr, currentGroup);
            int i17 = toWriter.slotsGapOwner;
            int i18 = toWriter.slotsGapLen;
            int length = objArr.length;
            int i19 = i17;
            int i21 = currentGroup;
            while (true) {
                zT0 = false;
                if (i21 >= i16) {
                    break;
                }
                if (i21 != currentGroup) {
                    int i22 = (i21 * 5) + 2;
                    iArr[i22] = iArr[i22] + i15;
                }
                int[] iArr2 = iArr;
                int i23 = currentGroup;
                iArr2[(i21 * 5) + 4] = toWriter.R(toWriter.P(iArr, i21) + iP, i19 >= i21 ? toWriter.slotsGapStart : 0, i18, length);
                if (i21 == i19) {
                    i19++;
                }
                i21++;
                currentGroup = i23;
                iArr = iArr2;
            }
            int[] iArr3 = iArr;
            toWriter.slotsGapOwner = i19;
            int iQ = C3920s4.q(fromWriter.anchors, fromIndex, fromWriter.f0());
            int iQ2 = C3920s4.q(fromWriter.anchors, i11, fromWriter.f0());
            if (iQ < iQ2) {
                ArrayList arrayList = fromWriter.anchors;
                ArrayList arrayList2 = new ArrayList(iQ2 - iQ);
                for (int i24 = iQ; i24 < iQ2; i24++) {
                    C3796b c3796b = (C3796b) arrayList.get(i24);
                    c3796b.c(c3796b.getLocation() + i15);
                    arrayList2.add(c3796b);
                }
                toWriter.anchors.addAll(C3920s4.q(toWriter.anchors, toWriter.getCurrentGroup(), toWriter.f0()), arrayList2);
                arrayList.subList(iQ, iQ2).clear();
                listN = arrayList2;
            } else {
                listN = u.n();
            }
            if (!listN.isEmpty()) {
                HashMap map = fromWriter.sourceInformationMap;
                HashMap map2 = toWriter.sourceInformationMap;
                if (map != null && map2 != null) {
                    int size = listN.size();
                    for (int i25 = 0; i25 < size; i25++) {
                        C3796b c3796b2 = listN.get(i25);
                        C3875m1 c3875m1 = (C3875m1) map.get(c3796b2);
                        if (c3875m1 != null) {
                            map.remove(c3796b2);
                            map2.put(c3796b2, c3875m1);
                        }
                    }
                }
            }
            int parent2 = toWriter.getParent();
            C3875m1 c3875m1K1 = toWriter.k1(parent);
            if (c3875m1K1 != null) {
                int iO3 = parent2 + 1;
                int currentGroup2 = toWriter.getCurrentGroup();
                int i26 = -1;
                while (iO3 < currentGroup2) {
                    i26 = iO3;
                    iO3 = C3920s4.o(toWriter.groups, iO3) + iO3;
                }
                c3875m1K1.b(toWriter, i26, currentGroup2);
            }
            int iL02 = fromWriter.L0(fromIndex);
            if (removeSourceGroup) {
                if (updateFromCursor) {
                    boolean z11 = iL02 >= 0;
                    if (z11) {
                        fromWriter.m1();
                        fromWriter.A(iL02 - fromWriter.getCurrentGroup());
                        fromWriter.m1();
                    }
                    fromWriter.A(fromIndex - fromWriter.getCurrentGroup());
                    boolean zS0 = fromWriter.S0();
                    if (z11) {
                        fromWriter.d1();
                        fromWriter.S();
                        fromWriter.d1();
                        fromWriter.S();
                    }
                    zT0 = zS0;
                } else {
                    zT0 = fromWriter.T0(fromIndex, iL0);
                    fromWriter.U0(iO, i12, fromIndex - 1);
                }
            }
            if (zT0) {
                C3804c0.c("Unexpectedly removed anchors");
            }
            int i27 = toWriter.nodeCount;
            int i28 = iArr3[i13 + 1];
            toWriter.nodeCount = i27 + ((1073741824 & i28) == 0 ? i28 & 67108863 : 1);
            if (updateToCursor) {
                toWriter.currentGroup = i16;
                toWriter.currentSlot = i14 + i12;
            }
            if (zL) {
                toWriter.v1(parent);
            }
            return listN;
        }

        static /* synthetic */ List c(Companion companion, SlotWriter slotWriter, int i11, SlotWriter slotWriter2, boolean z11, boolean z12, boolean z13, int i12, Object obj) {
            if ((i12 & 32) != 0) {
                z13 = true;
            }
            return companion.b(slotWriter, i11, slotWriter2, z11, z12, z13);
        }

        private Companion() {
        }
    }

    public SlotWriter(C3906q4 c3906q4) {
        this.table = c3906q4;
        this.groups = c3906q4.getGroups();
        this.slots = c3906q4.getSlots();
        this.anchors = c3906q4.l();
        this.sourceInformationMap = c3906q4.r();
        this.calledByMap = c3906q4.m();
        this.groupGapStart = c3906q4.getGroupsSize();
        this.groupGapLen = (this.groups.length / 5) - c3906q4.getGroupsSize();
        this.slotsGapStart = c3906q4.getSlotsSize();
        this.slotsGapLen = this.slots.length - c3906q4.getSlotsSize();
        this.slotsGapOwner = c3906q4.getGroupsSize();
        this.currentGroupEnd = c3906q4.getGroupsSize();
    }

    private final void A0(int originalLocation, int newLocation, int size) {
        C3796b c3796b;
        int iC;
        int i11 = size + originalLocation;
        int iF0 = f0();
        int iQ = C3920s4.q(this.anchors, originalLocation, iF0);
        ArrayList arrayList = new ArrayList();
        if (iQ >= 0) {
            while (iQ < this.anchors.size() && (iC = C((c3796b = this.anchors.get(iQ)))) >= originalLocation && iC < i11) {
                arrayList.add(c3796b);
                this.anchors.remove(iQ);
            }
        }
        int i12 = newLocation - originalLocation;
        int size2 = arrayList.size();
        for (int i13 = 0; i13 < size2; i13++) {
            C3796b c3796b2 = (C3796b) arrayList.get(i13);
            int iC2 = C(c3796b2) + i12;
            if (iC2 >= this.groupGapStart) {
                c3796b2.c(-(iF0 - iC2));
            } else {
                c3796b2.c(iC2);
            }
            this.anchors.add(C3920s4.q(this.anchors, iC2, iF0), c3796b2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void A1(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            int r0 = r4.i0(r5)
            int[] r1 = r4.groups
            int r2 = r1.length
            if (r0 >= r2) goto L15
            int r2 = r0 * 5
            r3 = 1
            int r2 = r2 + r3
            r1 = r1[r2]
            r2 = 1073741824(0x40000000, float:2.0)
            r1 = r1 & r2
            if (r1 == 0) goto L15
            goto L16
        L15:
            r3 = 0
        L16:
            if (r3 != 0) goto L31
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Updating the node of a group at "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = " that was not created with as a node group"
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            kotlin.C3804c0.c(r5)
        L31:
            java.lang.Object[] r5 = r4.slots
            int[] r1 = r4.groups
            int r0 = r4.K0(r1, r0)
            int r0 = r4.Q(r0)
            r5[r0] = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.SlotWriter.A1(int, java.lang.Object):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D0(int index) {
        int i11 = this.groupGapLen;
        int i12 = this.groupGapStart;
        if (i12 != index) {
            if (!this.anchors.isEmpty()) {
                t1(i12, index);
            }
            if (i11 > 0) {
                int[] iArr = this.groups;
                int i13 = index * 5;
                int i14 = i11 * 5;
                int i15 = i12 * 5;
                if (index < i12) {
                    n.l(iArr, iArr, i14 + i13, i13, i15);
                } else {
                    n.l(iArr, iArr, i15, i15 + i14, i13 + i14);
                }
            }
            if (index < i12) {
                i12 = index + i11;
            }
            int iY = Y();
            if (!(i12 < iY)) {
                C3804c0.c("Check failed");
            }
            while (i12 < iY) {
                int i16 = (i12 * 5) + 2;
                int i17 = this.groups[i16];
                int iO0 = O0(N0(i17), index);
                if (iO0 != i17) {
                    this.groups[i16] = iO0;
                }
                i12++;
                if (i12 == index) {
                    i12 += i11;
                }
            }
        }
        this.groupGapStart = index;
    }

    private final int E(int[] iArr, int i11) {
        return P(iArr, i11) + Integer.bitCount(iArr[(i11 * 5) + 1] >> 29);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F0(int index, int group) {
        int i11 = this.slotsGapLen;
        int i12 = this.slotsGapStart;
        int i13 = this.slotsGapOwner;
        if (i12 != index) {
            Object[] objArr = this.slots;
            if (index < i12) {
                System.arraycopy(objArr, index, objArr, index + i11, i12 - index);
            } else {
                int i14 = i12 + i11;
                System.arraycopy(objArr, i14, objArr, i12, (index + i11) - i14);
            }
        }
        int iMin = Math.min(group + 1, f0());
        if (i13 != iMin) {
            int length = this.slots.length - i11;
            if (iMin < i13) {
                int iI0 = i0(iMin);
                int iI02 = i0(i13);
                int i15 = this.groupGapStart;
                while (iI0 < iI02) {
                    int i16 = (iI0 * 5) + 4;
                    int i17 = this.groups[i16];
                    if (!(i17 >= 0)) {
                        C3804c0.c("Unexpected anchor value, expected a positive anchor");
                    }
                    this.groups[i16] = -((length - i17) + 1);
                    iI0++;
                    if (iI0 == i15) {
                        iI0 += this.groupGapLen;
                    }
                }
            } else {
                int iI03 = i0(i13);
                int iI04 = i0(iMin);
                while (iI03 < iI04) {
                    int i18 = (iI03 * 5) + 4;
                    int i19 = this.groups[i18];
                    if (!(i19 < 0)) {
                        C3804c0.c("Unexpected anchor value, expected a negative anchor");
                    }
                    this.groups[i18] = i19 + length + 1;
                    iI03++;
                    if (iI03 == this.groupGapStart) {
                        iI03 += this.groupGapLen;
                    }
                }
            }
            this.slotsGapOwner = iMin;
        }
        this.slotsGapStart = index;
    }

    private final boolean G(int group) {
        int iL0 = group + 1;
        int iL02 = group + l0(group);
        while (iL0 < iL02) {
            if ((this.groups[(i0(iL0) * 5) + 1] & 201326592) != 0) {
                return true;
            }
            iL0 += l0(iL0);
        }
        return false;
    }

    private final int H(int parent, int index) {
        int iL0 = l0(parent) + parent;
        int iO = parent + 1;
        int i11 = 0;
        while (iO < iL0 && i11 < index) {
            int iI0 = i0(iO);
            iO += C3920s4.o(this.groups, iI0);
            if (iO < iL0 && (this.groups[(iI0 * 5) + 1] & 536870912) == 0) {
                i11++;
            }
        }
        return iO;
    }

    private final void J() {
        int i11 = this.slotsGapStart;
        n.y(this.slots, null, i11, this.slotsGapLen + i11);
    }

    private final int K0(int[] iArr, int i11) {
        return P(iArr, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean L(int group) {
        return group >= 0 && (this.groups[(i0(group) * 5) + 1] & 201326592) != 0;
    }

    private final boolean M(int group) {
        return group >= 0 && (this.groups[(i0(group) * 5) + 1] & 67108864) != 0;
    }

    private final int M0(int[] iArr, int i11) {
        return N0(iArr[(i0(i11) * 5) + 2]);
    }

    private final int N(int anchor, int gapLen, int capacity) {
        return anchor < 0 ? (capacity - gapLen) + anchor + 1 : anchor;
    }

    private final int N0(int index) {
        return index > -2 ? index : (f0() + index) - (-2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int O(int index) {
        return P(this.groups, i0(index));
    }

    private final int O0(int index, int gapStart) {
        return index < gapStart ? index : -((f0() - index) + 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int P(int[] iArr, int i11) {
        return i11 >= Y() ? this.slots.length - this.slotsGapLen : N(iArr[(i11 * 5) + 4], this.slotsGapLen, this.slots.length);
    }

    private final Object P0(Object value) {
        Object objB1 = b1();
        a1(value);
        return objB1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int Q(int dataIndex) {
        return dataIndex + (this.slotsGapLen * (dataIndex < this.slotsGapStart ? 0 : 1));
    }

    private final void Q0() {
        i0 i0Var = this.pendingRecalculateMarks;
        if (i0Var != null) {
            while (C3849i3.d(i0Var)) {
                w1(C3849i3.f(i0Var), i0Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R(int index, int gapStart, int gapLen, int capacity) {
        return index > gapStart ? -(((capacity - gapLen) - index) + 1) : index;
    }

    private final boolean R0(int gapStart, int size, HashMap<C3796b, C3875m1> sourceInformationMap) {
        int i11 = size + gapStart;
        int iQ = C3920s4.q(this.anchors, i11, Y() - this.groupGapLen);
        if (iQ >= this.anchors.size()) {
            iQ--;
        }
        int i12 = iQ + 1;
        int i13 = 0;
        while (iQ >= 0) {
            C3796b c3796b = this.anchors.get(iQ);
            int iC = C(c3796b);
            if (iC < gapStart) {
                break;
            }
            if (iC < i11) {
                c3796b.c(Integer.MIN_VALUE);
                if (sourceInformationMap != null) {
                    sourceInformationMap.remove(c3796b);
                }
                if (i13 == 0) {
                    i13 = iQ + 1;
                }
                i12 = iQ;
            }
            iQ--;
        }
        boolean z11 = i12 < i13;
        if (z11) {
            this.anchors.subList(i12, i13).clear();
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T0(int start, int len) {
        if (len > 0) {
            ArrayList<C3796b> arrayList = this.anchors;
            D0(start);
            zR0 = arrayList.isEmpty() ? false : R0(start, len, this.sourceInformationMap);
            this.groupGapStart = start;
            this.groupGapLen += len;
            int i11 = this.slotsGapOwner;
            if (i11 > start) {
                this.slotsGapOwner = Math.max(start, i11 - len);
            }
            int i12 = this.currentGroupEnd;
            if (i12 >= this.groupGapStart) {
                this.currentGroupEnd = i12 - len;
            }
            int i13 = this.parent;
            if (M(i13)) {
                v1(i13);
            }
        }
        return zR0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U0(int start, int len, int group) {
        if (len > 0) {
            int i11 = this.slotsGapLen;
            int i12 = start + len;
            F0(i12, group);
            this.slotsGapStart = start;
            this.slotsGapLen = i11 + len;
            n.y(this.slots, null, start, i12);
            int i13 = this.currentSlotEnd;
            if (i13 >= start) {
                this.currentSlotEnd = i13 - len;
            }
        }
    }

    private final void W(int parent, int endGroup, int firstChild) {
        int iO0 = O0(parent, this.groupGapStart);
        while (firstChild < endGroup) {
            this.groups[(i0(firstChild) * 5) + 2] = iO0;
            int iO = C3920s4.o(this.groups, i0(firstChild)) + firstChild;
            W(firstChild, iO, firstChild + 1);
            firstChild = iO;
        }
    }

    private final int W0() {
        int iY = (Y() - this.groupGapLen) - this.endStack.g();
        this.currentGroupEnd = iY;
        return iY;
    }

    private final void X0() {
        this.endStack.h((Y() - this.groupGapLen) - this.currentGroupEnd);
    }

    private final int Y() {
        return this.groups.length / 5;
    }

    private final int g1(int[] iArr, int i11) {
        return i11 >= Y() ? this.slots.length - this.slotsGapLen : N(C3920s4.t(iArr, i11), this.slotsGapLen, this.slots.length);
    }

    private final int i0(int index) {
        return index + (this.groupGapLen * (index < this.groupGapStart ? 0 : 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    private final void o1(int key, Object objectKey, boolean isNode, Object aux) {
        int iO;
        C3875m1 c3875m1K1;
        int i11 = this.parent;
        Object[] objArr = this.insertCount > 0;
        this.nodeCountStack.h(this.nodeCount);
        if (objArr == true) {
            int i12 = this.currentGroup;
            int iP = P(this.groups, i0(i12));
            s0(1);
            this.currentSlot = iP;
            this.currentSlotEnd = iP;
            int iI0 = i0(i12);
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            ?? r12 = objectKey != companion.a() ? 1 : 0;
            ?? r13 = (isNode || aux == companion.a()) ? 0 : 1;
            int iR = R(iP, this.slotsGapStart, this.slotsGapLen, this.slots.length);
            if (iR >= 0 && this.slotsGapOwner < i12) {
                iR = -(((this.slots.length - this.slotsGapLen) - iR) + 1);
            }
            C3920s4.p(this.groups, iI0, key, isNode, r12, r13, this.parent, iR);
            int i13 = (isNode ? 1 : 0) + r12 + r13;
            if (i13 > 0) {
                t0(i13, i12);
                Object[] objArr2 = this.slots;
                int i14 = this.currentSlot;
                if (isNode) {
                    objArr2[i14] = aux;
                    i14++;
                }
                if (r12 != 0) {
                    objArr2[i14] = objectKey;
                    i14++;
                }
                if (r13 != 0) {
                    objArr2[i14] = aux;
                    i14++;
                }
                this.currentSlot = i14;
            }
            this.nodeCount = 0;
            iO = i12 + 1;
            this.parent = i12;
            this.currentGroup = iO;
            if (i11 >= 0 && (c3875m1K1 = k1(i11)) != null) {
                c3875m1K1.m(this, i12);
            }
        } else {
            this.startStack.h(i11);
            X0();
            int i15 = this.currentGroup;
            int iI02 = i0(i15);
            if (!s.e(aux, InterfaceC3901q.INSTANCE.a())) {
                if (isNode) {
                    y1(aux);
                } else {
                    u1(aux);
                }
            }
            this.currentSlot = g1(this.groups, iI02);
            this.currentSlotEnd = P(this.groups, i0(this.currentGroup + 1));
            int[] iArr = this.groups;
            this.nodeCount = iArr[(iI02 * 5) + 1] & 67108863;
            this.parent = i15;
            this.currentGroup = i15 + 1;
            iO = i15 + C3920s4.o(iArr, iI02);
        }
        this.currentGroupEnd = iO;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s0(int size) {
        if (size > 0) {
            int i11 = this.currentGroup;
            D0(i11);
            int i12 = this.groupGapStart;
            int i13 = this.groupGapLen;
            int[] iArr = this.groups;
            int length = iArr.length / 5;
            int i14 = length - i13;
            if (i13 < size) {
                int iMax = Math.max(Math.max(length * 2, i14 + size), 32);
                int[] iArr2 = new int[iMax * 5];
                int i15 = iMax - i14;
                n.l(iArr, iArr2, 0, 0, i12 * 5);
                n.l(iArr, iArr2, (i12 + i15) * 5, (i13 + i12) * 5, length * 5);
                this.groups = iArr2;
                i13 = i15;
            }
            int i16 = this.currentGroupEnd;
            if (i16 >= i12) {
                this.currentGroupEnd = i16 + size;
            }
            int i17 = i12 + size;
            this.groupGapStart = i17;
            this.groupGapLen = i13 - size;
            int iR = R(i14 > 0 ? O(i11 + size) : 0, this.slotsGapOwner >= i12 ? this.slotsGapStart : 0, this.slotsGapLen, this.slots.length);
            for (int i18 = i12; i18 < i17; i18++) {
                this.groups[(i18 * 5) + 4] = iR;
            }
            int i19 = this.slotsGapOwner;
            if (i19 >= i12) {
                this.slotsGapOwner = i19 + size;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t0(int size, int group) {
        if (size > 0) {
            F0(this.currentSlot, group);
            int i11 = this.slotsGapStart;
            int i12 = this.slotsGapLen;
            if (i12 < size) {
                Object[] objArr = this.slots;
                int length = objArr.length;
                int i13 = length - i12;
                int iMax = Math.max(Math.max(length * 2, i13 + size), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i14 = 0; i14 < iMax; i14++) {
                    objArr2[i14] = null;
                }
                int i15 = iMax - i13;
                int i16 = i12 + i11;
                System.arraycopy(objArr, 0, objArr2, 0, i11);
                System.arraycopy(objArr, i16, objArr2, i11 + i15, length - i16);
                this.slots = objArr2;
                i12 = i15;
            }
            int i17 = this.currentSlotEnd;
            if (i17 >= i11) {
                this.currentSlotEnd = i17 + size;
            }
            this.slotsGapStart = i11 + size;
            this.slotsGapLen = i12 - size;
        }
    }

    private final void t1(int previousGapStart, int newGapStart) {
        C3796b c3796b;
        int iA;
        C3796b c3796b2;
        int iA2;
        int i11;
        int iY = Y() - this.groupGapLen;
        if (previousGapStart >= newGapStart) {
            for (int iQ = C3920s4.q(this.anchors, newGapStart, iY); iQ < this.anchors.size() && (iA = (c3796b = this.anchors.get(iQ)).getLocation()) >= 0; iQ++) {
                c3796b.c(-(iY - iA));
            }
            return;
        }
        for (int iQ2 = C3920s4.q(this.anchors, previousGapStart, iY); iQ2 < this.anchors.size() && (iA2 = (c3796b2 = this.anchors.get(iQ2)).getLocation()) < 0 && (i11 = iA2 + iY) < newGapStart; iQ2++) {
            c3796b2.c(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v1(int group) {
        if (group >= 0) {
            i0 i0VarC = this.pendingRecalculateMarks;
            if (i0VarC == null) {
                i0VarC = C3849i3.c(null, 1, null);
                this.pendingRecalculateMarks = i0VarC;
            }
            C3849i3.a(i0VarC, group);
        }
    }

    private final void w1(int group, i0 set) {
        int iI0 = i0(group);
        boolean zG = G(group);
        int[] iArr = this.groups;
        if (((iArr[(iI0 * 5) + 1] & 67108864) != 0) != zG) {
            C3920s4.v(iArr, iI0, zG);
            int iL0 = L0(group);
            if (iL0 >= 0) {
                C3849i3.a(set, iL0);
            }
        }
    }

    private final void x1(int[] iArr, int i11, int i12) {
        iArr[(i11 * 5) + 4] = R(i12, this.slotsGapStart, this.slotsGapLen, this.slots.length);
    }

    public static /* synthetic */ void z0(SlotWriter slotWriter, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = slotWriter.parent;
        }
        slotWriter.y0(i11);
    }

    public final void A(int amount) {
        boolean z11 = false;
        if (!(amount >= 0)) {
            C3804c0.c("Cannot seek backwards");
        }
        if (!(this.insertCount <= 0)) {
            C3828f3.b("Cannot call seek() while inserting");
        }
        if (amount == 0) {
            return;
        }
        int i11 = this.currentGroup + amount;
        if (i11 >= this.parent && i11 <= this.currentGroupEnd) {
            z11 = true;
        }
        if (!z11) {
            C3804c0.c("Cannot seek outside the current group (" + this.parent + '-' + this.currentGroupEnd + ')');
        }
        this.currentGroup = i11;
        int iP = P(this.groups, i0(i11));
        this.currentSlot = iP;
        this.currentSlotEnd = iP;
    }

    public final C3796b B(int index) {
        ArrayList<C3796b> arrayList = this.anchors;
        int iS = C3920s4.s(arrayList, index, f0());
        if (iS >= 0) {
            return arrayList.get(iS);
        }
        if (index > this.groupGapStart) {
            index = -(f0() - index);
        }
        C3796b c3796b = new C3796b(index);
        arrayList.add(-(iS + 1), c3796b);
        return c3796b;
    }

    public final List<C3796b> B0(C3906q4 table, int index, boolean removeSourceGroup) {
        if (!(this.insertCount > 0)) {
            C3804c0.c("Check failed");
        }
        if (index != 0 || this.currentGroup != 0 || this.table.getGroupsSize() != 0 || C3920s4.o(table.getGroups(), index) != table.getGroupsSize()) {
            SlotWriter slotWriterA = table.A();
            try {
                List<C3796b> listB = INSTANCE.b(slotWriterA, index, this, true, true, removeSourceGroup);
                slotWriterA.K(true);
                return listB;
            } catch (Throwable th2) {
                slotWriterA.K(false);
                throw th2;
            }
        }
        int[] iArr = this.groups;
        Object[] objArr = this.slots;
        ArrayList<C3796b> arrayList = this.anchors;
        HashMap<C3796b, C3875m1> map = this.sourceInformationMap;
        j0<k0> j0Var = this.calledByMap;
        int[] groups = table.getGroups();
        int groupsSize = table.getGroupsSize();
        Object[] slots = table.getSlots();
        int slotsSize = table.getSlotsSize();
        HashMap<C3796b, C3875m1> mapR = table.r();
        j0<k0> j0VarM = table.m();
        this.groups = groups;
        this.slots = slots;
        this.anchors = table.l();
        this.groupGapStart = groupsSize;
        this.groupGapLen = (groups.length / 5) - groupsSize;
        this.slotsGapStart = slotsSize;
        this.slotsGapLen = slots.length - slotsSize;
        this.slotsGapOwner = groupsSize;
        this.sourceInformationMap = mapR;
        this.calledByMap = j0VarM;
        table.C(iArr, 0, objArr, 0, arrayList, map, j0Var);
        return this.anchors;
    }

    public final void B1() {
        this.sourceInformationMap = this.table.r();
        this.calledByMap = this.table.m();
    }

    public final int C(C3796b anchor) {
        int iA = anchor.getLocation();
        return iA < 0 ? f0() + iA : iA;
    }

    public final void C0(int offset) {
        boolean z11 = true;
        if (!(this.insertCount == 0)) {
            C3804c0.c("Cannot move a group while inserting");
        }
        if (!(offset >= 0)) {
            C3804c0.c("Parameter offset is out of bounds");
        }
        if (offset == 0) {
            return;
        }
        int i11 = this.currentGroup;
        int i12 = this.parent;
        int i13 = this.currentGroupEnd;
        int iO = i11;
        for (int i14 = offset; i14 > 0; i14--) {
            iO += C3920s4.o(this.groups, i0(iO));
            if (!(iO <= i13)) {
                C3804c0.c("Parameter offset is out of bounds");
            }
        }
        int iO2 = C3920s4.o(this.groups, i0(iO));
        int iP = P(this.groups, i0(this.currentGroup));
        int iP2 = P(this.groups, i0(iO));
        int i15 = iO + iO2;
        int iP3 = P(this.groups, i0(i15));
        int i16 = iP3 - iP2;
        t0(i16, Math.max(this.currentGroup - 1, 0));
        s0(iO2);
        int[] iArr = this.groups;
        int iI0 = i0(i15) * 5;
        n.l(iArr, iArr, i0(i11) * 5, iI0, (iO2 * 5) + iI0);
        if (i16 > 0) {
            Object[] objArr = this.slots;
            int iQ = Q(iP2 + i16);
            System.arraycopy(objArr, iQ, objArr, iP, Q(iP3 + i16) - iQ);
        }
        int i17 = iP2 + i16;
        int i18 = i17 - iP;
        int i19 = this.slotsGapStart;
        int i21 = this.slotsGapLen;
        int length = this.slots.length;
        int i22 = this.slotsGapOwner;
        int i23 = i11 + iO2;
        int i24 = i11;
        while (i24 < i23) {
            boolean z12 = z11;
            int iI02 = i0(i24);
            int i25 = i24;
            int i26 = i18;
            x1(iArr, iI02, R(P(iArr, iI02) - i18, i22 < iI02 ? 0 : i19, i21, length));
            i24 = i25 + 1;
            z11 = z12;
            i18 = i26;
        }
        A0(i15, i11, iO2);
        if (T0(i15, iO2)) {
            C3804c0.c("Unexpectedly removed anchors");
        }
        W(i12, this.currentGroupEnd, i11);
        if (i16 > 0) {
            U0(i17, i16, i15 - 1);
        }
    }

    public final void D(C3796b anchor, Object value) {
        if (!(this.insertCount == 0)) {
            C3804c0.c("Can only append a slot if not current inserting");
        }
        int i11 = this.currentSlot;
        int i12 = this.currentSlotEnd;
        int iC = C(anchor);
        int iP = P(this.groups, i0(iC + 1));
        this.currentSlot = iP;
        this.currentSlotEnd = iP;
        t0(1, iC);
        if (i11 >= iP) {
            i11++;
            i12++;
        }
        this.slots[iP] = value;
        this.currentSlot = i11;
        this.currentSlotEnd = i12;
    }

    public final List<C3796b> E0(int offset, C3906q4 table, int index) {
        if (!(this.insertCount <= 0 && l0(this.currentGroup + offset) == 1)) {
            C3804c0.c("Check failed");
        }
        int i11 = this.currentGroup;
        int i12 = this.currentSlot;
        int i13 = this.currentSlotEnd;
        A(offset);
        m1();
        F();
        SlotWriter slotWriterA = table.A();
        try {
            List<C3796b> listC = Companion.c(INSTANCE, slotWriterA, index, this, false, true, false, 32, null);
            slotWriterA.K(true);
            T();
            S();
            this.currentGroup = i11;
            this.currentSlot = i12;
            this.currentSlotEnd = i13;
            return listC;
        } catch (Throwable th2) {
            slotWriterA.K(false);
            throw th2;
        }
    }

    public final void F() {
        int i11 = this.insertCount;
        this.insertCount = i11 + 1;
        if (i11 == 0) {
            X0();
        }
    }

    public final List<C3796b> G0(C3796b anchor, int offset, SlotWriter writer) {
        if (!(writer.insertCount > 0)) {
            C3804c0.c("Check failed");
        }
        if (!(this.insertCount == 0)) {
            C3804c0.c("Check failed");
        }
        if (!anchor.b()) {
            C3804c0.c("Check failed");
        }
        int iC = C(anchor) + offset;
        int i11 = this.currentGroup;
        if (!(i11 <= iC && iC < this.currentGroupEnd)) {
            C3804c0.c("Check failed");
        }
        int iL0 = L0(iC);
        int iL02 = l0(iC);
        int iJ0 = w0(iC) ? 1 : J0(iC);
        List<C3796b> listC = Companion.c(INSTANCE, this, iC, writer, false, false, false, 32, null);
        v1(iL0);
        boolean z11 = iJ0 > 0;
        while (iL0 >= i11) {
            int iI0 = i0(iL0);
            int[] iArr = this.groups;
            C3920s4.w(iArr, iI0, C3920s4.o(iArr, iI0) - iL02);
            if (z11) {
                int[] iArr2 = this.groups;
                int i12 = iArr2[(iI0 * 5) + 1];
                if ((1073741824 & i12) != 0) {
                    z11 = false;
                } else {
                    C3920s4.y(iArr2, iI0, (i12 & 67108863) - iJ0);
                }
            }
            iL0 = L0(iL0);
        }
        if (z11) {
            if (!(this.nodeCount >= iJ0)) {
                C3804c0.c("Check failed");
            }
            this.nodeCount -= iJ0;
        }
        return listC;
    }

    public final Object H0(int index) {
        int iI0 = i0(index);
        int[] iArr = this.groups;
        if ((iArr[(iI0 * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0) {
            return this.slots[Q(K0(iArr, iI0))];
        }
        return null;
    }

    public final Object I(int slotIndex) {
        int iQ = Q(slotIndex);
        Object[] objArr = this.slots;
        Object obj = objArr[iQ];
        objArr[iQ] = InterfaceC3901q.INSTANCE.a();
        return obj;
    }

    public final Object I0(C3796b anchor) {
        return H0(anchor.e(this));
    }

    public final int J0(int index) {
        return this.groups[(i0(index) * 5) + 1] & 67108863;
    }

    public final void K(boolean normalClose) {
        this.closed = true;
        if (normalClose && this.startStack.tos == 0) {
            D0(f0());
            F0(this.slots.length - this.slotsGapLen, this.groupGapStart);
            J();
            Q0();
        }
        this.table.f(this, this.groups, this.groupGapStart, this.slots, this.slotsGapStart, this.anchors, this.sourceInformationMap, this.calledByMap);
    }

    public final int L0(int index) {
        return M0(this.groups, index);
    }

    public final int S() {
        q0<Object> q0VarB;
        boolean z11 = this.insertCount > 0;
        int i11 = this.currentGroup;
        int i12 = this.currentGroupEnd;
        int i13 = this.parent;
        int iI0 = i0(i13);
        int i14 = this.nodeCount;
        int i15 = i11 - i13;
        int i16 = (iI0 * 5) + 1;
        boolean z12 = (this.groups[i16] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0;
        if (z11) {
            j0<q0<Object>> j0Var = this.deferredSlotWrites;
            if (j0Var != null && (q0VarB = j0Var.b(i13)) != null) {
                Object[] objArr = q0VarB.content;
                int i17 = q0VarB._size;
                for (int i18 = 0; i18 < i17; i18++) {
                    P0(objArr[i18]);
                }
                j0Var.o(i13);
            }
            C3920s4.w(this.groups, iI0, i15);
            C3920s4.y(this.groups, iI0, i14);
            this.nodeCount = this.nodeCountStack.g() + (z12 ? 1 : i14);
            int iM0 = M0(this.groups, i13);
            this.parent = iM0;
            int iF0 = iM0 < 0 ? f0() : i0(iM0 + 1);
            int iP = iF0 >= 0 ? P(this.groups, iF0) : 0;
            this.currentSlot = iP;
            this.currentSlotEnd = iP;
            return i14;
        }
        if (!(i11 == i12)) {
            C3804c0.c("Expected to be at the end of a group");
        }
        int iO = C3920s4.o(this.groups, iI0);
        int[] iArr = this.groups;
        int i19 = iArr[i16] & 67108863;
        C3920s4.w(iArr, iI0, i15);
        C3920s4.y(this.groups, iI0, i14);
        int iG = this.startStack.g();
        W0();
        this.parent = iG;
        int iM02 = M0(this.groups, i13);
        int iG2 = this.nodeCountStack.g();
        this.nodeCount = iG2;
        if (iM02 == iG) {
            this.nodeCount = iG2 + (z12 ? 0 : i14 - i19);
            return i14;
        }
        int i21 = i15 - iO;
        int i22 = z12 ? 0 : i14 - i19;
        if (i21 != 0 || i22 != 0) {
            while (iM02 != 0 && iM02 != iG && (i22 != 0 || i21 != 0)) {
                int iI02 = i0(iM02);
                if (i21 != 0) {
                    C3920s4.w(this.groups, iI02, C3920s4.o(this.groups, iI02) + i21);
                }
                if (i22 != 0) {
                    int[] iArr2 = this.groups;
                    C3920s4.y(iArr2, iI02, (iArr2[(iI02 * 5) + 1] & 67108863) + i22);
                }
                int[] iArr3 = this.groups;
                if ((iArr3[(iI02 * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0) {
                    i22 = 0;
                }
                iM02 = M0(iArr3, iM02);
            }
        }
        this.nodeCount += i22;
        return i14;
    }

    public final boolean S0() {
        C3796b c3796bR1;
        if (!(this.insertCount == 0)) {
            C3804c0.c("Cannot remove group while inserting");
        }
        int i11 = this.currentGroup;
        int i12 = this.currentSlot;
        int iP = P(this.groups, i0(i11));
        int iC1 = c1();
        C3875m1 c3875m1K1 = k1(this.parent);
        if (c3875m1K1 != null && (c3796bR1 = r1(i11)) != null) {
            c3875m1K1.k(c3796bR1);
        }
        i0 i0Var = this.pendingRecalculateMarks;
        if (i0Var != null) {
            while (C3849i3.d(i0Var) && C3849i3.e(i0Var) >= i11) {
                C3849i3.f(i0Var);
            }
        }
        boolean zT0 = T0(i11, this.currentGroup - i11);
        U0(iP, this.currentSlot - iP, i11 - 1);
        this.currentGroup = i11;
        this.currentSlot = i12;
        this.nodeCount -= iC1;
        return zT0;
    }

    public final void T() {
        if (!(this.insertCount > 0)) {
            C3828f3.b("Unbalanced begin/end insert");
        }
        int i11 = this.insertCount - 1;
        this.insertCount = i11;
        if (i11 == 0) {
            if (!(this.nodeCountStack.tos == this.startStack.tos)) {
                C3804c0.c("startGroup/endGroup mismatch while inserting");
            }
            W0();
        }
    }

    public final void U(int index) {
        boolean z11 = false;
        if (!(this.insertCount <= 0)) {
            C3804c0.c("Cannot call ensureStarted() while inserting");
        }
        int i11 = this.parent;
        if (i11 != index) {
            if (index >= i11 && index < this.currentGroupEnd) {
                z11 = true;
            }
            if (!z11) {
                C3804c0.c("Started group at " + index + " must be a subgroup of the group at " + i11);
            }
            int i12 = this.currentGroup;
            int i13 = this.currentSlot;
            int i14 = this.currentSlotEnd;
            this.currentGroup = index;
            m1();
            this.currentGroup = i12;
            this.currentSlot = i13;
            this.currentSlotEnd = i14;
        }
    }

    public final void V(C3796b anchor) {
        U(anchor.e(this));
    }

    public final void V0() {
        if (!(this.insertCount == 0)) {
            C3804c0.c("Cannot reset when inserting");
        }
        Q0();
        this.currentGroup = 0;
        this.currentGroupEnd = Y() - this.groupGapLen;
        this.currentSlot = 0;
        this.currentSlotEnd = 0;
        this.nodeCount = 0;
    }

    public final void X(int group, p<? super Integer, Object, l30.j0> block) {
        int i11;
        int i12;
        int afterGroupIndex;
        p<? super Integer, Object, l30.j0> pVar = block;
        int iL0 = L0(group);
        int iF0 = f0();
        int iL02 = l0(group) + group;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i13 = group;
        k0 k0VarB = null;
        i0 i0Var = null;
        while (i13 < iL02) {
            int iO = O(i13);
            int i14 = i13 + 1;
            int iO2 = O(i14);
            while (true) {
                i11 = 0;
                if (iO >= iO2) {
                    break;
                }
                Object obj = this.slots[Q(iO)];
                if (!(obj instanceof C3843h4) || (afterGroupIndex = ((C3843h4) obj).getAfterGroupIndex()) < 0) {
                    pVar.invoke(Integer.valueOf(iO), obj);
                } else {
                    int iH = H(i13, afterGroupIndex);
                    if (k0VarB == null) {
                        k0VarB = t.b();
                    }
                    if (i0Var == null) {
                        i0Var = new i0(i11, 1, defaultConstructorMarker);
                    }
                    k0VarB.g(iH);
                    i0Var.k(iH);
                    i0Var.k(iO);
                }
                iO++;
            }
            int iL03 = i14 < iF0 ? L0(i14) : -1;
            if (iL03 != i13) {
                while (true) {
                    if (i0Var == null || k0VarB == null || !k0VarB.s(i13)) {
                        i12 = iF0;
                    } else {
                        int i15 = i0Var._size;
                        int i16 = i15 / 2;
                        int i17 = i11;
                        int i18 = i17;
                        while (i18 < i16) {
                            int i19 = i18 * 2;
                            int i21 = iF0;
                            int iE = i0Var.e(i19);
                            if (iE == i13) {
                                int iE2 = i0Var.e(i19 + 1);
                                pVar.invoke(Integer.valueOf(iE2), this.slots[Q(iE2)]);
                            } else if (i19 != i17) {
                                int i22 = i17 + 1;
                                i0Var.r(i17, iE);
                                i17 += 2;
                                i0Var.r(i22, i0Var.e(i19 + 1));
                            } else {
                                i17 += 2;
                            }
                            i18++;
                            pVar = block;
                            iF0 = i21;
                        }
                        i12 = iF0;
                        if (i17 != i15) {
                            i0Var.q(i17, i15);
                        }
                    }
                    if (i13 == group || iL0 == iL03) {
                        break;
                    }
                    i13 = iL0;
                    iF0 = i12;
                    i11 = 0;
                    iL0 = L0(iL0);
                    pVar = block;
                }
            } else {
                i12 = iF0;
            }
            pVar = block;
            iL0 = iL03;
            i13 = i14;
            iF0 = i12;
            defaultConstructorMarker = null;
        }
    }

    public final void Y0(C3796b anchor) {
        A(anchor.e(this) - this.currentGroup);
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final boolean getClosed() {
        return this.closed;
    }

    public final Object Z0(int group, int index, Object value) {
        int iQ = Q(h1(group, index));
        Object[] objArr = this.slots;
        Object obj = objArr[iQ];
        objArr[iQ] = value;
        return obj;
    }

    public final boolean a0() {
        return this.calledByMap != null;
    }

    public final void a1(Object value) {
        if (!(this.currentSlot <= this.currentSlotEnd)) {
            C3804c0.c("Writing to an invalid slot");
        }
        this.slots[Q(this.currentSlot - 1)] = value;
    }

    public final boolean b0() {
        return this.sourceInformationMap != null;
    }

    public final Object b1() {
        if (this.insertCount > 0) {
            t0(1, this.parent);
        }
        Object[] objArr = this.slots;
        int i11 = this.currentSlot;
        this.currentSlot = i11 + 1;
        return objArr[Q(i11)];
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final int getCurrentGroup() {
        return this.currentGroup;
    }

    public final int c1() {
        int iI0 = i0(this.currentGroup);
        int iO = this.currentGroup + C3920s4.o(this.groups, iI0);
        this.currentGroup = iO;
        this.currentSlot = P(this.groups, i0(iO));
        int i11 = this.groups[(iI0 * 5) + 1];
        if ((1073741824 & i11) != 0) {
            return 1;
        }
        return i11 & 67108863;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final int getCurrentGroupEnd() {
        return this.currentGroupEnd;
    }

    public final void d1() {
        int i11 = this.currentGroupEnd;
        this.currentGroup = i11;
        this.currentSlot = P(this.groups, i0(i11));
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final int getParent() {
        return this.parent;
    }

    public final Object e1(int groupIndex, int index) {
        int iG1 = g1(this.groups, i0(groupIndex));
        int iP = P(this.groups, i0(groupIndex + 1));
        int i11 = index + iG1;
        if (iG1 > i11 || i11 >= iP) {
            return InterfaceC3901q.INSTANCE.a();
        }
        return this.slots[Q(i11)];
    }

    public final int f0() {
        return Y() - this.groupGapLen;
    }

    public final Object f1(C3796b anchor, int index) {
        return e1(C(anchor), index);
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final C3906q4 getTable() {
        return this.table;
    }

    public final Object h0(int index) {
        int iI0 = i0(index);
        int[] iArr = this.groups;
        return (iArr[(iI0 * 5) + 1] & 268435456) != 0 ? this.slots[E(iArr, iI0)] : InterfaceC3901q.INSTANCE.a();
    }

    public final int h1(int group, int index) {
        int iG1 = g1(this.groups, i0(group));
        int i11 = iG1 + index;
        if (!(i11 >= iG1 && i11 < P(this.groups, i0(group + 1)))) {
            C3804c0.c("Write to an invalid slot index " + index + " for group " + group);
        }
        return i11;
    }

    public final int i1(int groupIndex) {
        return P(this.groups, i0(groupIndex + 1));
    }

    public final int j0(int index) {
        return this.groups[i0(index) * 5];
    }

    public final int j1(int groupIndex) {
        return g1(this.groups, i0(groupIndex));
    }

    public final Object k0(int index) {
        int iI0 = i0(index);
        int[] iArr = this.groups;
        if ((iArr[(iI0 * 5) + 1] & 536870912) != 0) {
            return this.slots[C3920s4.r(iArr, iI0)];
        }
        return null;
    }

    public final C3875m1 k1(int group) {
        C3796b c3796bR1;
        HashMap<C3796b, C3875m1> map = this.sourceInformationMap;
        if (map == null || (c3796bR1 = r1(group)) == null) {
            return null;
        }
        return map.get(c3796bR1);
    }

    public final int l0(int index) {
        return C3920s4.o(this.groups, i0(index));
    }

    public final void l1(int key, Object objectKey, Object aux) {
        o1(key, objectKey, false, aux);
    }

    public final int m0(int group) {
        q0<Object> q0VarB;
        int iJ1 = this.currentSlot - j1(group);
        j0<q0<Object>> j0Var = this.deferredSlotWrites;
        return iJ1 + ((j0Var == null || (q0VarB = j0Var.b(group)) == null) ? 0 : q0VarB.get_size());
    }

    public final void m1() {
        if (!(this.insertCount == 0)) {
            C3804c0.c("Key must be supplied when inserting");
        }
        InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
        o1(0, companion.a(), false, companion.a());
    }

    public final boolean n0(int index) {
        return (this.groups[(i0(index) * 5) + 1] & 536870912) != 0;
    }

    public final void n1(int key, Object dataKey) {
        o1(key, dataKey, false, InterfaceC3901q.INSTANCE.a());
    }

    public final boolean o0(C3796b groupAnchor, C3796b anchor) {
        int iC = C(groupAnchor);
        int iO = C3920s4.o(this.groups, iC) + iC;
        int iA = anchor.getLocation();
        return iC <= iA && iA < iO;
    }

    public final boolean p0(int index) {
        return q0(index, this.currentGroup);
    }

    public final void p1(int key, Object objectKey) {
        o1(key, objectKey, true, InterfaceC3901q.INSTANCE.a());
    }

    public final boolean q0(int index, int group) {
        int iB;
        int iY;
        if (group == this.parent) {
            iY = this.currentGroupEnd;
        } else if (group <= this.startStack.f(0) && (iB = this.startStack.b(group)) >= 0) {
            iY = (Y() - this.groupGapLen) - this.endStack.d(iB);
        } else {
            int iL0 = l0(group);
            iY = iL0 + group;
        }
        return index > group && index < iY;
    }

    public final void q1(int count) {
        if (!(count > 0)) {
            C3804c0.c("Check failed");
        }
        int i11 = this.parent;
        int iG1 = g1(this.groups, i0(i11));
        int iP = P(this.groups, i0(i11 + 1)) - count;
        if (!(iP >= iG1)) {
            C3804c0.c("Check failed");
        }
        U0(iP, count, i11);
        int i12 = this.currentSlot;
        if (i12 >= iG1) {
            this.currentSlot = i12 - count;
        }
    }

    public final boolean r0(int index) {
        int i11 = this.parent;
        if (index <= i11 || index >= this.currentGroupEnd) {
            return i11 == 0 && index == 0;
        }
        return true;
    }

    public final C3796b r1(int group) {
        if (group < 0 || group >= f0()) {
            return null;
        }
        return C3920s4.n(this.anchors, group, f0());
    }

    public final Object s1(Object value) {
        if (this.insertCount <= 0 || this.currentSlot == this.slotsGapStart) {
            return P0(value);
        }
        j0<q0<Object>> j0Var = this.deferredSlotWrites;
        DefaultConstructorMarker defaultConstructorMarker = null;
        int i11 = 1;
        int i12 = 0;
        if (j0Var == null) {
            j0Var = new j0<>(i12, i11, defaultConstructorMarker);
        }
        this.deferredSlotWrites = j0Var;
        int i13 = this.parent;
        q0<Object> q0VarB = j0Var.b(i13);
        if (q0VarB == null) {
            q0VarB = new q0<>(i12, i11, defaultConstructorMarker);
            j0Var.r(i13, q0VarB);
        }
        q0VarB.n(value);
        return InterfaceC3901q.INSTANCE.a();
    }

    public String toString() {
        return "SlotWriter(current = " + this.currentGroup + " end=" + this.currentGroupEnd + " size = " + f0() + " gap=" + this.groupGapStart + '-' + (this.groupGapStart + this.groupGapLen) + ')';
    }

    public final boolean u0() {
        return this.currentGroup == this.currentGroupEnd;
    }

    public final void u1(Object value) {
        int iI0 = i0(this.currentGroup);
        if (!((this.groups[(iI0 * 5) + 1] & 268435456) != 0)) {
            C3804c0.c("Updating the data of a group that was not created with a data slot");
        }
        this.slots[Q(E(this.groups, iI0))] = value;
    }

    public final boolean v0() {
        int i11 = this.currentGroup;
        return i11 < this.currentGroupEnd && (this.groups[(i0(i11) * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0;
    }

    public final boolean w0(int index) {
        return (this.groups[(i0(index) * 5) + 1] & WXVideoFileObject.FILE_SIZE_LIMIT) != 0;
    }

    public final boolean x0(int index) {
        return i0(index) * 5 < this.groups.length;
    }

    public final void y0(int group) {
        int iI0 = i0(group);
        int[] iArr = this.groups;
        int i11 = (iI0 * 5) + 1;
        if ((iArr[i11] & 134217728) != 0) {
            return;
        }
        C3920s4.x(iArr, iI0, true);
        if ((this.groups[i11] & 67108864) != 0) {
            return;
        }
        v1(L0(group));
    }

    public final void y1(Object value) {
        A1(this.currentGroup, value);
    }

    public final void z1(C3796b anchor, Object value) {
        A1(anchor.e(this), value);
    }
}

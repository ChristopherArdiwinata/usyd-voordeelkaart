package kotlin;

import c4.f;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import f2.h0;
import f2.h1;
import f2.j0;
import f2.t0;
import h4.IntRef;
import h4.a0;
import h4.m;
import h4.r;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.n;
import kotlin.collections.u;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.u0;
import l30.z;
import n4.ComposeStackTraceFrame;
import n4.ObjectLocation;
import n4.e;
import n4.g;
import n4.j;
import n4.q;
import p30.h;
import z30.l;
import z30.p;

/* JADX INFO: renamed from: z3.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ComposerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u009e\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b*\u0002¾\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0004\u0081\u0003Ç\u0001BQ\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0014H\u0002¢\u0006\u0004\b!\u0010\u0016J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010\u0016J\u0019\u0010$\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020(2\u0006\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020(H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\u00142\u0006\u00102\u001a\u00020(H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0014H\u0002¢\u0006\u0004\b5\u0010\u0016J\u000f\u00106\u001a\u00020\u0014H\u0002¢\u0006\u0004\b6\u0010\u0016J\u000f\u00107\u001a\u00020\u0014H\u0002¢\u0006\u0004\b7\u0010\u0016J!\u0010;\u001a\u00020\u00142\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b;\u0010<J3\u0010@\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010=\u001a\u0004\u0018\u00010\u001d2\u0006\u0010?\u001a\u00020>2\b\u0010:\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u00020\u00142\u0006\u00109\u001a\u0002082\b\u0010C\u001a\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u000208H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00142\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\u0014H\u0002¢\u0006\u0004\bL\u0010\u0016J\u0017\u0010N\u001a\u00020\u00192\u0006\u0010M\u001a\u00020\u0019H\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010Q\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00192\u0006\u0010P\u001a\u00020\u0019H\u0002¢\u0006\u0004\bQ\u0010RJ/\u0010V\u001a\u00020\u00192\u0006\u0010S\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u00192\u0006\u0010U\u001a\u00020\u0019H\u0002¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\bX\u0010OJ\u0017\u0010Y\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\bY\u0010OJ\u001f\u0010[\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020\u0019H\u0002¢\u0006\u0004\b[\u0010RJ\u000f\u0010\\\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\\\u0010\u0016J'\u0010`\u001a\u00020\u00142\u0006\u0010]\u001a\u00020\u00192\u0006\u0010^\u001a\u00020\u00192\u0006\u0010_\u001a\u00020\u0019H\u0002¢\u0006\u0004\b`\u0010aJ\u001f\u0010c\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u00192\u0006\u0010b\u001a\u00020\u0019H\u0002¢\u0006\u0004\bc\u0010RJ/\u0010g\u001a\u00060dj\u0002`e2\u0006\u0010+\u001a\u00020\u00192\u0006\u0010T\u001a\u00020\u00192\n\u0010f\u001a\u00060dj\u0002`eH\u0002¢\u0006\u0004\bg\u0010hJ\u001b\u0010j\u001a\u00020\u0019*\u00020i2\u0006\u0010+\u001a\u00020\u0019H\u0002¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u00020\u0014H\u0002¢\u0006\u0004\bl\u0010\u0016J\u000f\u0010m\u001a\u00020\u0014H\u0002¢\u0006\u0004\bm\u0010\u0016J\u0017\u0010p\u001a\u00020\u00142\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bp\u0010qJ%\u0010t\u001a\u0010\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\u0014\u0018\u00010r2\u0006\u0010o\u001a\u00020nH\u0002¢\u0006\u0004\bt\u0010uJ9\u0010{\u001a\u00020\u00142\u000e\u0010w\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0v2\u0006\u0010x\u001a\u00020(2\b\u0010y\u001a\u0004\u0018\u00010\u001d2\u0006\u0010z\u001a\u000208H\u0002¢\u0006\u0004\b{\u0010|J/\u0010\u0081\u0001\u001a\u00020\u00142\u001b\u0010\u0080\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u007f\u0012\u0006\u0012\u0004\u0018\u00010\u007f0~0}H\u0002¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001Jp\u0010\u008a\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010\u0083\u00012\f\b\u0002\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0084\u00012\f\b\u0002\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0084\u00012\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u00192\u001d\b\u0002\u0010\u0087\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0~0}2\u000e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0015\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008c\u0001H\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J,\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010}2\u0006\u0010+\u001a\u00020\u00192\t\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001J9\u0010\u0095\u0001\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\u000f\u0010w\u001a\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0088\u0001H\u0002¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J \u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001d*\u00020i2\u0006\u0010M\u001a\u00020\u0019H\u0002¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J\u0011\u0010\u0099\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u0099\u0001\u0010\u0016J\u0011\u0010\u009a\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009a\u0001\u0010\u0016J\u001c\u0010\u009d\u0001\u001a\u00020\u00142\b\u0010\u009c\u0001\u001a\u00030\u009b\u0001H\u0002¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u0011\u0010\u009f\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b\u009f\u0001\u0010\u0016J\u001a\u0010¡\u0001\u001a\u00020\u00142\u0007\u0010 \u0001\u001a\u00020\u0019H\u0002¢\u0006\u0005\b¡\u0001\u0010\u001cJ\u0011\u0010¢\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¢\u0001\u0010\u0016J\u0011\u0010£\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b£\u0001\u0010\u0016J\u0011\u0010¤\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0005\b¤\u0001\u0010\u0016J\u0019\u0010¥\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b¥\u0001\u0010\u001cJ\u0011\u0010¦\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b¦\u0001\u0010\u0016J\u0019\u0010§\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0005\b§\u0001\u0010\u001cJ\u0011\u0010\u0083\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b\u0083\u0001\u0010\u0016J\u0011\u0010¨\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b¨\u0001\u0010\u0016J\u0011\u0010©\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b©\u0001\u0010\u0016J#\u0010ª\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0005\bª\u0001\u0010 J\u0011\u0010«\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\b«\u0001\u0010\u0016J\u0011\u0010¬\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b¬\u0001\u0010\u0016J\u0011\u0010\u00ad\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b\u00ad\u0001\u0010\u0016J\u0011\u0010®\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b®\u0001\u0010\u0016J\u0011\u0010¯\u0001\u001a\u00020\u0014H\u0000¢\u0006\u0005\b¯\u0001\u0010\u0016J\u0011\u0010°\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b°\u0001\u0010\u0016J\u0011\u0010±\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b±\u0001\u0010\u0016J)\u0010´\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010²\u00012\u000e\u0010³\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0088\u0001H\u0016¢\u0006\u0006\b´\u0001\u0010µ\u0001J\u0011\u0010¶\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¶\u0001\u0010\u0016J\u0011\u0010·\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b·\u0001\u0010\u0016J#\u0010¸\u0001\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b¸\u0001\u0010 J\u0011\u0010¹\u0001\u001a\u00020\u0014H\u0016¢\u0006\u0005\b¹\u0001\u0010\u0016J\u000f\u0010º\u0001\u001a\u00020\u0014¢\u0006\u0005\bº\u0001\u0010\u0016J\u000f\u0010»\u0001\u001a\u00020\u0014¢\u0006\u0005\b»\u0001\u0010\u0016J\u001a\u0010½\u0001\u001a\u00020\u00142\u0007\u0010¼\u0001\u001a\u00020\u0019H\u0016¢\u0006\u0005\b½\u0001\u0010\u001cJD\u0010¿\u0001\u001a\u00020\u0014\"\u0005\b\u0000\u0010«\u0001\"\u0005\b\u0001\u0010²\u00012\u0006\u0010#\u001a\u00028\u00002\u001a\u0010\u0089\u0001\u001a\u0015\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00140¾\u0001H\u0016¢\u0006\u0006\b¿\u0001\u0010À\u0001J\u0014\u0010Á\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u0014\u0010Ã\u0001\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0006\bÃ\u0001\u0010Â\u0001J\u001c\u0010Ä\u0001\u001a\u0002082\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u001c\u0010Æ\u0001\u001a\u0002082\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0006\bÆ\u0001\u0010Å\u0001J\u001a\u0010Ç\u0001\u001a\u0002082\u0006\u0010#\u001a\u000208H\u0017¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u001b\u0010Ê\u0001\u001a\u0002082\u0007\u0010#\u001a\u00030É\u0001H\u0017¢\u0006\u0006\bÊ\u0001\u0010Ë\u0001J\u001a\u0010Ì\u0001\u001a\u0002082\u0006\u0010#\u001a\u00020dH\u0017¢\u0006\u0006\bÌ\u0001\u0010Í\u0001J\u001b\u0010Ï\u0001\u001a\u0002082\u0007\u0010#\u001a\u00030Î\u0001H\u0017¢\u0006\u0006\bÏ\u0001\u0010Ð\u0001J\u001a\u0010Ñ\u0001\u001a\u0002082\u0006\u0010#\u001a\u00020\u0019H\u0017¢\u0006\u0006\bÑ\u0001\u0010Ò\u0001J\u001b\u0010Ó\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\bÓ\u0001\u0010%J\u001b\u0010Ô\u0001\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0001¢\u0006\u0005\bÔ\u0001\u0010%J\"\u0010Ö\u0001\u001a\u00020\u00142\u000e\u0010Õ\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0088\u0001H\u0016¢\u0006\u0006\bÖ\u0001\u0010µ\u0001J\u001f\u0010Ø\u0001\u001a\u00020\u00142\u000b\u0010#\u001a\u0007\u0012\u0002\b\u00030×\u0001H\u0017¢\u0006\u0006\bØ\u0001\u0010Ù\u0001J\u0011\u0010Ú\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bÚ\u0001\u0010\u0016J)\u0010Ý\u0001\u001a\u00020\u00142\u0015\u0010Ü\u0001\u001a\u0010\u0012\u000b\b\u0001\u0012\u0007\u0012\u0002\b\u00030×\u00010Û\u0001H\u0017¢\u0006\u0006\bÝ\u0001\u0010Þ\u0001J\u0011\u0010ß\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bß\u0001\u0010\u0016J(\u0010á\u0001\u001a\u00028\u0000\"\u0005\b\u0000\u0010²\u00012\r\u0010\u001a\u001a\t\u0012\u0004\u0012\u00028\u00000à\u0001H\u0017¢\u0006\u0006\bá\u0001\u0010â\u0001J\u0012\u0010ã\u0001\u001a\u00020\u0004H\u0016¢\u0006\u0006\bã\u0001\u0010ä\u0001J%\u0010æ\u0001\u001a\u0002082\u0006\u0010o\u001a\u00020n2\t\u0010å\u0001\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0006\bæ\u0001\u0010ç\u0001J\u0011\u0010è\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bè\u0001\u0010\u0016J$\u0010ë\u0001\u001a\u0002082\u0007\u0010é\u0001\u001a\u0002082\u0007\u0010ê\u0001\u001a\u00020\u0019H\u0017¢\u0006\u0006\bë\u0001\u0010ì\u0001J\u0011\u0010í\u0001\u001a\u00020\u0014H\u0017¢\u0006\u0005\bí\u0001\u0010\u0016J\u001a\u0010ï\u0001\u001a\u00020\u00142\u0007\u0010î\u0001\u001a\u000208H\u0017¢\u0006\u0005\bï\u0001\u0010KJ\u001a\u0010ð\u0001\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u0019H\u0017¢\u0006\u0006\bð\u0001\u0010ñ\u0001J\u0015\u0010ó\u0001\u001a\u0005\u0018\u00010ò\u0001H\u0017¢\u0006\u0006\bó\u0001\u0010ô\u0001J/\u0010õ\u0001\u001a\u00020\u00142\u001b\u0010\u0080\u0001\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u007f\u0012\u0006\u0012\u0004\u0018\u00010\u007f0~0}H\u0017¢\u0006\u0006\bõ\u0001\u0010\u0082\u0001J\u001d\u0010ö\u0001\u001a\u00030\u008c\u00012\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0000¢\u0006\u0006\bö\u0001\u0010÷\u0001J\u0017\u0010ø\u0001\u001a\t\u0012\u0005\u0012\u00030\u0090\u00010}¢\u0006\u0006\bø\u0001\u0010ù\u0001JC\u0010ü\u0001\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\r\u0010w\u001a\t\u0012\u0004\u0012\u00020\u00140\u0088\u00012\n\u0010û\u0001\u001a\u0005\u0018\u00010ú\u0001H\u0000¢\u0006\u0006\bü\u0001\u0010ý\u0001J\"\u0010þ\u0001\u001a\u00020\u00142\u000e\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020\u00140\u0088\u0001H\u0000¢\u0006\u0006\bþ\u0001\u0010µ\u0001J4\u0010ÿ\u0001\u001a\u0002082\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0093\u00012\n\u0010û\u0001\u001a\u0005\u0018\u00010ú\u0001H\u0000¢\u0006\u0006\bÿ\u0001\u0010\u0080\u0002J&\u0010\u0081\u0002\u001a\u00020\u00142\u0014\u0010\u0094\u0001\u001a\u000f\u0012\u0004\u0012\u00020n\u0012\u0004\u0012\u00020\u001d0\u0093\u0001¢\u0006\u0006\b\u0081\u0002\u0010\u0082\u0002J\u0014\u0010\u0083\u0002\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0006\b\u0083\u0002\u0010Â\u0001J\u001b\u0010\u0084\u0002\u001a\u00020\u00142\b\u0010#\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0005\b\u0084\u0002\u0010%J\u001b\u0010\u0086\u0002\u001a\u00020\u00142\u0007\u0010o\u001a\u00030\u0085\u0002H\u0016¢\u0006\u0006\b\u0086\u0002\u0010\u0087\u0002R\"\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bÇ\u0001\u0010\u0088\u0002\u001a\u0006\b\u0089\u0002\u0010\u008a\u0002R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010\u008b\u0002R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010\u008c\u0002R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0001\u0010\u008d\u0002R\u0018\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010\u008e\u0002R\u0018\u0010\r\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÏ\u0001\u0010\u008e\u0002R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u001e\u0010\u0011\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bï\u0001\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R \u0010\u0096\u0002\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010B0\u0094\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010\u0095\u0002R\u001b\u0010\u0099\u0002\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0002\u0010\u0098\u0002R\u0019\u0010\u009a\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010ª\u0001R\u0019\u0010\u009b\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010ª\u0001R\u0019\u0010\u009c\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010ª\u0001R\u0018\u0010\u009f\u0002\u001a\u00030\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÝ\u0001\u0010\u009e\u0002R\u001c\u0010£\u0002\u001a\u0005\u0018\u00010 \u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0002\u0010¢\u0002R\u001c\u0010¦\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010¥\u0002R\u0019\u0010¨\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010§\u0002R\u0019\u0010ª\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010§\u0002R\u0019\u0010¬\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0002\u0010§\u0002R\u001f\u0010\u0087\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00020\u00ad\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010¯\u0002R\u0018\u0010°\u0002\u001a\u00030\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u009e\u0002R\u0019\u0010²\u0002\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010±\u0002R\"\u0010µ\u0002\u001a\u000b\u0012\u0004\u0012\u00020(\u0018\u00010³\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010´\u0002R\u0019\u0010¶\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010§\u0002R\u0018\u0010·\u0002\u001a\u00030\u009d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010\u009e\u0002R\u0019\u0010¸\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010§\u0002R\u0019\u0010º\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0002\u0010ª\u0001R\u0019\u0010»\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010ª\u0001R\u0019\u0010¼\u0002\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010ª\u0001R\u0019\u0010½\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010§\u0002R\u0018\u0010Á\u0002\u001a\u00030¾\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0002\u0010À\u0002R\u001e\u0010Â\u0002\u001a\t\u0012\u0004\u0012\u00020n0\u0094\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010\u0095\u0002R)\u0010Å\u0002\u001a\u0002082\u0006\u0010#\u001a\u0002088\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\b¨\u0001\u0010§\u0002\u001a\u0006\bÃ\u0002\u0010Ä\u0002R)\u0010Ç\u0002\u001a\u0002082\u0006\u0010#\u001a\u0002088\u0000@BX\u0080\u000e¢\u0006\u0010\n\u0006\bª\u0001\u0010§\u0002\u001a\u0006\bÆ\u0002\u0010Ä\u0002R)\u0010Í\u0002\u001a\u00020i8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b±\u0001\u0010È\u0002\u001a\u0006\bÉ\u0002\u0010Ê\u0002\"\u0006\bË\u0002\u0010Ì\u0002R)\u0010Ò\u0002\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¸\u0001\u0010\u008c\u0002\u001a\u0006\bÎ\u0002\u0010Ï\u0002\"\u0006\bÐ\u0002\u0010Ñ\u0002R\u001a\u0010Õ\u0002\u001a\u00030Ó\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ô\u0002R\u0019\u0010Ö\u0002\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010§\u0002R\u001b\u0010×\u0002\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bí\u0001\u0010±\u0002R+\u0010Ü\u0002\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010\u008e\u0002\u001a\u0006\bØ\u0002\u0010Ù\u0002\"\u0006\bÚ\u0002\u0010Û\u0002R\u0018\u0010à\u0002\u001a\u00030Ý\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0002\u0010ß\u0002R\u001a\u0010â\u0002\u001a\u00030\u009b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010á\u0002R\u001a\u0010å\u0002\u001a\u00030ã\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010ä\u0002R\u001c\u0010ç\u0002\u001a\u0005\u0018\u00010ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010æ\u0002R\"\u0010ì\u0002\u001a\u0005\u0018\u00010è\u00028@X\u0080\u0004¢\u0006\u0010\n\u0006\b²\u0001\u0010é\u0002\u001a\u0006\bê\u0002\u0010ë\u0002R \u0010ð\u0002\u001a\u00030í\u00028\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\bã\u0001\u0010î\u0002\u001a\u0006\b©\u0002\u0010ï\u0002R/\u0010G\u001a\u0002082\u0006\u0010#\u001a\u0002088\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\b«\u0001\u0010§\u0002\u0012\u0005\bñ\u0002\u0010\u0016\u001a\u0006\b\u008f\u0002\u0010Ä\u0002R8\u0010ô\u0002\u001a\u00060dj\u0002`e2\n\u0010#\u001a\u00060dj\u0002`e8\u0016@RX\u0097\u000e¢\u0006\u0017\n\u0006\b¦\u0001\u0010±\u0001\u0012\u0005\bó\u0002\u0010\u0016\u001a\u0006\b¡\u0002\u0010ò\u0002R\u001c\u0010÷\u0002\u001a\u0005\u0018\u00010õ\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010ö\u0002R\u001d\u0010ú\u0002\u001a\u0004\u0018\u00010\u001d*\u00020i8BX\u0082\u0004¢\u0006\b\u001a\u0006\bø\u0002\u0010ù\u0002R\u0017\u0010ü\u0002\u001a\u0002088@X\u0080\u0004¢\u0006\b\u001a\u0006\bû\u0002\u0010Ä\u0002R\u001e\u0010þ\u0002\u001a\u0002088VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bý\u0002\u0010\u0016\u001a\u0006\bÞ\u0002\u0010Ä\u0002R\u001e\u0010\u0080\u0003\u001a\u0002088VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÿ\u0002\u0010\u0016\u001a\u0006\b\u0097\u0002\u0010Ä\u0002R\u0016\u0010\u0082\u0003\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0003\u0010'R\u0018\u0010\u0084\u0003\u001a\u00030õ\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¿\u0002\u0010\u0083\u0003R\u0018\u0010\u0087\u0003\u001a\u00030\u0085\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b«\u0002\u0010\u0086\u0003R\u0019\u0010\u008a\u0003\u001a\u0004\u0018\u00010n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0088\u0003\u0010\u0089\u0003R\u001a\u0010\u008c\u0003\u001a\u0005\u0018\u00010\u0085\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¹\u0002\u0010\u008b\u0003¨\u0006\u008d\u0003"}, d2 = {"Lz3/x;", "Lz3/q;", "Lz3/d;", "applier", "Lz3/e0;", "parentContext", "Lz3/q4;", "slotTable", "", "Lz3/g4;", "abandonSet", "La4/a;", "changes", "lateChanges", "Lz3/q0;", "observerHolder", "Lz3/h0;", "composition", "<init>", "(Lz3/d;Lz3/e0;Lz3/q4;Ljava/util/Set;La4/a;La4/a;Lz3/q0;Lz3/h0;)V", "Ll30/j0;", i.f21754o, "()V", "B0", "f0", "", "key", "D1", "(I)V", "", "dataKey", "E1", "(ILjava/lang/Object;)V", "z0", "x1", "value", "O1", "(Ljava/lang/Object;)V", "p1", "()I", "Lz3/e3;", "q0", "()Lz3/e3;", "group", "r0", "(I)Lz3/e3;", "parentScope", "currentProviders", "N1", "(Lz3/e3;Lz3/e3;)Lz3/e3;", "providers", "n1", "(Lz3/e3;)V", "C0", "p0", "I0", "", "isNode", "data", "F1", "(ZLjava/lang/Object;)V", "objectKey", "Lz3/l1;", "kind", "C1", "(ILjava/lang/Object;ILjava/lang/Object;)V", "Lz3/d3;", "newPending", "D0", "(ZLz3/d3;)V", "expectedNodeCount", "inserting", "F0", "(IZ)V", "y0", "(Z)V", "k1", "index", "V0", "(I)I", "newCount", "M1", "(II)V", "groupLocation", "recomposeGroup", "recomposeIndex", "d1", "(IIII)I", "g1", "Q1", "count", "L1", "m0", "oldGroup", "newGroup", "commonRoot", "o1", "(III)V", "nearestCommonRoot", "x0", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "recomposeKey", "o0", "(IIJ)J", "Lz3/p4;", "Q0", "(Lz3/p4;I)I", "y1", "j0", "Lz3/p3;", "scope", "E0", "(Lz3/p3;)V", "Lkotlin/Function1;", "Lz3/d0;", "G0", "(Lz3/p3;)Lz30/l;", "Lz3/b2;", "content", "locals", "parameter", "force", "W0", "(Lz3/b2;Lz3/e3;Ljava/lang/Object;Z)V", "", "Ll30/s;", "Lz3/e2;", "references", "R0", "(Ljava/util/List;)V", "R", "Lz3/w0;", "from", "to", "invalidations", "Lkotlin/Function0;", "block", "i1", "(Lz3/w0;Lz3/w0;Ljava/lang/Integer;Ljava/util/List;Lz30/a;)Ljava/lang/Object;", "Ln4/a;", "s0", "()Ln4/a;", "dataOffset", "Ln4/d;", "z1", "(ILjava/lang/Integer;)Ljava/util/List;", "Lb4/g;", "invalidationsRequested", "v0", "(Lf2/t0;Lz30/p;)V", "c1", "(Lz3/p4;I)Ljava/lang/Object;", "R1", "S1", "Lz3/b;", "anchor", "m1", "(Lz3/b;)V", "l1", "groupBeingRemoved", "r1", "q1", "H0", "l0", m20.a.f49006c, "W", "Y", i.f21753n, "z", "I", "V", "k0", "A", "u0", "t0", "n", "J", "T", "factory", "M", "(Lz30/a;)V", "u", "y", "K", "C", "G1", "A0", "marker", "r", "Lkotlin/Function2;", "f", "(Ljava/lang/Object;Lz30/p;)V", "a1", "()Ljava/lang/Object;", "b1", "X", "(Ljava/lang/Object;)Z", "G", "b", "(Z)Z", "", "c", "(F)Z", "e", "(J)Z", "", "g", "(D)Z", "d", "(I)Z", "P1", "J1", "effect", m20.a.f49005b, "Lz3/m3;", i.f21760u, "(Lz3/m3;)V", "x", "", "values", "o", "([Lz3/m3;)V", "O", "Lz3/j0;", "Q", "(Lz3/j0;)Ljava/lang/Object;", "U", "()Lz3/e0;", "instance", "I1", "(Lz3/p3;Ljava/lang/Object;)Z", "w1", "parametersChanged", "flags", "q", "(ZI)Z", "N", "changed", "i", "j", "(I)Lz3/q;", "Lz3/m4;", "m", "()Lz3/m4;", "U0", "B1", "(Ljava/lang/Object;)Ln4/a;", "e1", "()Ljava/util/List;", "Lz3/n4;", "shouldPause", "n0", "(Lf2/t0;Lz30/p;Lz3/n4;)V", "f1", "h1", "(Lf2/t0;Lz3/n4;)Z", "K1", "(Lf2/t0;)V", "E", "w", "Lz3/n3;", "v", "(Lz3/n3;)V", "Lz3/d;", "l", "()Lz3/d;", "Lz3/e0;", "Lz3/q4;", "Ljava/util/Set;", "La4/a;", "h", "Lz3/q0;", "Lz3/h0;", "K0", "()Lz3/h0;", "Lz3/s5;", "Ljava/util/ArrayList;", "pendingStack", "k", "Lz3/d3;", "pending", "nodeIndex", "groupNodeCount", "rGroupIndex", "Lz3/n1;", "Lz3/n1;", "parentStateStack", "", "p", "[I", "nodeCountOverrides", "Lf2/h0;", "Lf2/h0;", "nodeCountVirtualOverrides", "Z", "forceRecomposeScopes", "s", "forciblyRecompose", "t", "nodeExpected", "", "Lz3/p1;", "Ljava/util/List;", "entersStack", "Lz3/e3;", "rootProvider", "Lf2/j0;", "Lf2/j0;", "providerUpdates", "providersInvalid", "providersInvalidStack", "reusing", "B", "reusingGroup", "childrenComposing", "compositionToken", "sourceMarkersEnabled", "z3/x$c", "F", "Lz3/x$c;", "derivedStateObserver", "invalidateStack", "Z0", "()Z", "isComposing", "isDisposed$runtime", "isDisposed", "Lz3/p4;", "P0", "()Lz3/p4;", "setReader$runtime", "(Lz3/p4;)V", "reader", "getInsertTable$runtime", "()Lz3/q4;", "setInsertTable$runtime", "(Lz3/q4;)V", "insertTable", "Lz3/t4;", "Lz3/t4;", "writer", "writerHasAProvider", "providerCache", "M0", "()La4/a;", "setDeferredChanges$runtime", "(La4/a;)V", "deferredChanges", "La4/b;", i.f21752m, "La4/b;", "changeListWriter", "Lz3/b;", "insertAnchor", "La4/c;", "La4/c;", "insertFixups", "Lz3/n4;", "shouldPauseCallback", "Ln4/j;", "Ln4/j;", "N0", "()Ln4/j;", "errorContext", "Lp30/h;", "Lp30/h;", "()Lp30/h;", "applyCoroutineContext", "getInserting$annotations", "()J", "getCompositeKeyHashCode$annotations", "compositeKeyHashCode", "Ln4/g;", "Ln4/g;", "_compositionData", "O0", "(Lz3/p4;)Ljava/lang/Object;", "node", "J0", "areChildrenComposing", "getDefaultsInvalid$annotations", "defaultsInvalid", "getSkipping$annotations", "skipping", "a", "currentMarker", "()Ln4/g;", "compositionData", "Lz3/o0;", "()Lz3/o0;", "currentCompositionLocalMap", "L0", "()Lz3/p3;", "currentRecomposeScope", "()Lz3/n3;", "recomposeScope", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3950x implements InterfaceC3901q {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean reusing;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int childrenComposing;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private int compositionToken;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean sourceMarkersEnabled;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final c derivedStateObserver;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final ArrayList<C3898p3> invalidateStack;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean isComposing;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private boolean isDisposed;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private SlotReader reader;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private C3906q4 insertTable;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private SlotWriter writer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private boolean writerHasAProvider;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private InterfaceC3821e3 providerCache;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private a4.a deferredChanges;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final a4.b changeListWriter;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private C3796b insertAnchor;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private a4.c insertFixups;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private InterfaceC3885n4 shouldPauseCallback;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private final j errorContext;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private final h applyCoroutineContext;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private boolean inserting;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private long compositeKeyHashCode;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private g _compositionData;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final InterfaceC3810d<?> applier;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final AbstractC3818e0 parentContext;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final C3906q4 slotTable;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Set<InterfaceC3836g4> abandonSet;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private a4.a changes;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private a4.a lateChanges;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final C3902q0 observerHolder;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final C3839h0 composition;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private C3814d3 pending;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int nodeIndex;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int groupNodeCount;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private int rGroupIndex;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private int[] nodeCountOverrides;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private h0 nodeCountVirtualOverrides;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private boolean forceRecomposeScopes;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean forciblyRecompose;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private boolean nodeExpected;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private j0<InterfaceC3821e3> providerUpdates;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean providersInvalid;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<C3814d3> pendingStack = C3921s5.c(null, 1, null);

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 parentStateStack = new C3882n1();

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final List<C3896p1> invalidations = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 entersStack = new C3882n1();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private InterfaceC3821e3 rootProvider = r.a();

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final C3882n1 providersInvalidStack = new C3882n1();

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private int reusingGroup = -1;

    /* JADX INFO: renamed from: z3.x$b */
    /* JADX INFO: compiled from: ComposerImpl.kt */
    @Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B-\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0018H\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ3\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0010¢\u0006\u0004\b#\u0010$J3\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00180\"2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010!\u001a\u00020 2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00180\"H\u0010¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\b(\u0010\u0017J\u000f\u0010*\u001a\u00020)H\u0010¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020)¢\u0006\u0004\b,\u0010-J\u001d\u00101\u001a\u00020\f2\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0010¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\fH\u0010¢\u0006\u0004\b3\u0010\u000eJ\u000f\u00104\u001a\u00020\fH\u0010¢\u0006\u0004\b4\u0010\u000eJ\u0017\u00107\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\f2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b9\u00108J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u00106\u001a\u000205H\u0010¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u00020\f2\u0006\u00106\u001a\u0002052\u0006\u0010=\u001a\u00020:2\n\u0010?\u001a\u0006\u0012\u0002\b\u00030>H\u0010¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0010¢\u0006\u0004\bB\u0010\u0017J\u001d\u0010E\u001a\u00020D2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0\u001cH\u0016¢\u0006\u0004\bE\u0010FR\u001e\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u001e\u0010G\u001a\u0004\bH\u0010IR\u001a\u0010\u0006\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b#\u0010J\u001a\u0004\bK\u0010LR\u001a\u0010\u0007\u001a\u00020\u00058\u0010X\u0090\u0004¢\u0006\f\n\u0004\b9\u0010J\u001a\u0004\bM\u0010LR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0010X\u0090\u0004¢\u0006\f\n\u0004\b4\u0010N\u001a\u0004\bO\u0010PR0\u0010V\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0.\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u00102R\u001d\u0010Y\u001a\b\u0012\u0004\u0012\u00020W0.8\u0006¢\u0006\f\n\u0004\bK\u0010R\u001a\u0004\bX\u0010TR+\u0010^\u001a\u00020)2\u0006\u0010Z\u001a\u00020)8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010[\u001a\u0004\b\\\u0010+\"\u0004\b]\u0010-R\u0014\u0010_\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bQ\u0010LR\u0014\u0010a\u001a\u00020\u00058PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b`\u0010LR\u0014\u0010e\u001a\u00020b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010\u0015\u001a\u00020f8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bg\u0010h¨\u0006i"}, d2 = {"Lz3/x$b;", "Lz3/e0;", "", "Landroidx/compose/runtime/CompositeKeyHashCode;", "compositeKeyHashCode", "", "collectingParameterInformation", "collectingSourceInformation", "Lz3/q0;", "observerHolder", "<init>", "(Lz3/x;JZZLz3/q0;)V", "Ll30/j0;", "A", "()V", "Lz3/q;", "composer", "t", "(Lz3/q;)V", "y", "Lz3/w0;", "composition", "z", "(Lz3/w0;)V", "Lz3/p3;", "scope", "u", "(Lz3/p3;)V", "Lkotlin/Function0;", "content", "a", "(Lz3/w0;Lz30/p;)V", "Lz3/n4;", "shouldPause", "Lf2/h1;", "b", "(Lz3/w0;Lz3/n4;Lz30/p;)Lf2/h1;", "invalidScopes", "r", "(Lz3/w0;Lz3/n4;Lf2/h1;)Lf2/h1;", "o", "Lz3/e3;", "j", "()Lz3/e3;", "E", "(Lz3/e3;)V", "", "Ln4/g;", "table", "s", "(Ljava/util/Set;)V", "x", "d", "Lz3/e2;", "reference", "n", "(Lz3/e2;)V", "c", "Lz3/d2;", "q", "(Lz3/e2;)Lz3/d2;", "data", "Lz3/d;", "applier", "p", "(Lz3/e2;Lz3/d2;Lz3/d;)V", "v", "action", "Lz3/h;", "w", "(Lz30/a;)Lz3/h;", "J", "h", "()J", "Z", "f", "()Z", "g", "Lz3/q0;", "l", "()Lz3/q0;", "e", "Ljava/util/Set;", "getInspectionTables", "()Ljava/util/Set;", "setInspectionTables", "inspectionTables", "Lz3/x;", "B", "composers", "<set-?>", "Lz3/i2;", "C", m20.a.f49006c, "compositionLocalScope", "collectingCallByInformation", "m", "stackTraceEnabled", "Lp30/h;", "k", "()Lp30/h;", "effectCoroutineContext", "Lz3/d0;", "i", "()Lz3/d0;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public final class b extends AbstractC3818e0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final long compositeKeyHashCode;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final boolean collectingParameterInformation;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final boolean collectingSourceInformation;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final C3902q0 observerHolder;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private Set<Set<g>> inspectionTables;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final Set<C3950x> composers = new LinkedHashSet();

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private final InterfaceC3848i2 compositionLocalScope = C3837g5.i(r.a(), C3837g5.o());

        public b(long j11, boolean z11, boolean z12, C3902q0 c3902q0) {
            this.compositeKeyHashCode = j11;
            this.collectingParameterInformation = z11;
            this.collectingSourceInformation = z12;
            this.observerHolder = c3902q0;
        }

        private final InterfaceC3821e3 C() {
            return (InterfaceC3821e3) this.compositionLocalScope.getValue();
        }

        private final void D(InterfaceC3821e3 interfaceC3821e3) {
            this.compositionLocalScope.setValue(interfaceC3821e3);
        }

        public final void A() {
            if (this.composers.isEmpty()) {
                return;
            }
            Set<Set<g>> set = this.inspectionTables;
            if (set != null) {
                for (C3950x c3950x : this.composers) {
                    Iterator<Set<g>> it = set.iterator();
                    while (it.hasNext()) {
                        it.next().remove(c3950x.F());
                    }
                }
            }
            this.composers.clear();
        }

        public final Set<C3950x> B() {
            return this.composers;
        }

        public final void E(InterfaceC3821e3 scope) {
            D(scope);
        }

        @Override // kotlin.AbstractC3818e0
        public void a(InterfaceC3944w0 composition, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
            C3950x.this.parentContext.a(composition, content);
        }

        @Override // kotlin.AbstractC3818e0
        public h1<C3898p3> b(InterfaceC3944w0 composition, InterfaceC3885n4 shouldPause, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
            return C3950x.this.parentContext.b(composition, shouldPause, content);
        }

        @Override // kotlin.AbstractC3818e0
        public void c(C3820e2 reference) {
            C3950x.this.parentContext.c(reference);
        }

        @Override // kotlin.AbstractC3818e0
        public void d() {
            C3950x.this.childrenComposing--;
        }

        @Override // kotlin.AbstractC3818e0
        public boolean e() {
            return C3950x.this.parentContext.e();
        }

        @Override // kotlin.AbstractC3818e0
        /* JADX INFO: renamed from: f, reason: from getter */
        public boolean getCollectingParameterInformation() {
            return this.collectingParameterInformation;
        }

        @Override // kotlin.AbstractC3818e0
        /* JADX INFO: renamed from: g, reason: from getter */
        public boolean getCollectingSourceInformation() {
            return this.collectingSourceInformation;
        }

        @Override // kotlin.AbstractC3818e0
        /* JADX INFO: renamed from: h, reason: from getter */
        public long getCompositeKeyHashCode() {
            return this.compositeKeyHashCode;
        }

        @Override // kotlin.AbstractC3818e0
        public InterfaceC3811d0 i() {
            return C3950x.this.getComposition();
        }

        @Override // kotlin.AbstractC3818e0
        public InterfaceC3821e3 j() {
            return C();
        }

        @Override // kotlin.AbstractC3818e0
        /* JADX INFO: renamed from: k */
        public h getEffectCoroutineContext() {
            return C3950x.this.parentContext.getEffectCoroutineContext();
        }

        @Override // kotlin.AbstractC3818e0
        /* JADX INFO: renamed from: l, reason: from getter */
        public C3902q0 getObserverHolder() {
            return this.observerHolder;
        }

        @Override // kotlin.AbstractC3818e0
        public boolean m() {
            return C3950x.this.parentContext.m();
        }

        @Override // kotlin.AbstractC3818e0
        public void n(C3820e2 reference) {
            C3950x.this.parentContext.n(reference);
        }

        @Override // kotlin.AbstractC3818e0
        public void o(InterfaceC3944w0 composition) {
            C3950x.this.parentContext.o(C3950x.this.getComposition());
            C3950x.this.parentContext.o(composition);
        }

        @Override // kotlin.AbstractC3818e0
        public void p(C3820e2 reference, C3813d2 data, InterfaceC3810d<?> applier) {
            C3950x.this.parentContext.p(reference, data, applier);
        }

        @Override // kotlin.AbstractC3818e0
        public C3813d2 q(C3820e2 reference) {
            return C3950x.this.parentContext.q(reference);
        }

        @Override // kotlin.AbstractC3818e0
        public h1<C3898p3> r(InterfaceC3944w0 composition, InterfaceC3885n4 shouldPause, h1<C3898p3> invalidScopes) {
            return C3950x.this.parentContext.r(composition, shouldPause, invalidScopes);
        }

        @Override // kotlin.AbstractC3818e0
        public void s(Set<g> table) {
            Set hashSet = this.inspectionTables;
            if (hashSet == null) {
                hashSet = new HashSet();
                this.inspectionTables = hashSet;
            }
            hashSet.add(table);
        }

        @Override // kotlin.AbstractC3818e0
        public void t(InterfaceC3901q composer) {
            s.g(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
            super.t((C3950x) composer);
            this.composers.add(composer);
        }

        @Override // kotlin.AbstractC3818e0
        public void u(C3898p3 scope) {
            C3950x.this.parentContext.u(scope);
        }

        @Override // kotlin.AbstractC3818e0
        public void v(InterfaceC3944w0 composition) {
            C3950x.this.parentContext.v(composition);
        }

        @Override // kotlin.AbstractC3818e0
        public InterfaceC3838h w(z30.a<l30.j0> action) {
            return C3950x.this.parentContext.w(action);
        }

        @Override // kotlin.AbstractC3818e0
        public void x() {
            C3950x.this.childrenComposing++;
        }

        @Override // kotlin.AbstractC3818e0
        public void y(InterfaceC3901q composer) {
            Set<Set<g>> set = this.inspectionTables;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    Set set2 = (Set) it.next();
                    s.g(composer, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                    set2.remove(((C3950x) composer).F());
                }
            }
            u0.a(this.composers).remove(composer);
        }

        @Override // kotlin.AbstractC3818e0
        public void z(InterfaceC3944w0 composition) {
            C3950x.this.parentContext.z(composition);
        }
    }

    /* JADX INFO: renamed from: z3.x$c */
    /* JADX INFO: compiled from: ComposerImpl.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"z3/x$c", "Lz3/a1;", "Lz3/z0;", "derivedState", "Ll30/j0;", "a", "(Lz3/z0;)V", "b", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c implements InterfaceC3790a1 {
        c() {
        }

        @Override // kotlin.InterfaceC3790a1
        public void a(InterfaceC3965z0<?> derivedState) {
            C3950x.this.childrenComposing++;
        }

        @Override // kotlin.InterfaceC3790a1
        public void b(InterfaceC3965z0<?> derivedState) {
            C3950x.this.childrenComposing--;
        }
    }

    public C3950x(InterfaceC3810d<?> interfaceC3810d, AbstractC3818e0 abstractC3818e0, C3906q4 c3906q4, Set<InterfaceC3836g4> set, a4.a aVar, a4.a aVar2, C3902q0 c3902q0, C3839h0 c3839h0) {
        this.applier = interfaceC3810d;
        this.parentContext = abstractC3818e0;
        this.slotTable = c3906q4;
        this.abandonSet = set;
        this.changes = aVar;
        this.lateChanges = aVar2;
        this.observerHolder = c3902q0;
        this.composition = c3839h0;
        this.sourceMarkersEnabled = abstractC3818e0.getCollectingSourceInformation() || abstractC3818e0.e();
        this.derivedStateObserver = new c();
        this.invalidateStack = C3921s5.c(null, 1, null);
        SlotReader slotReaderX = c3906q4.x();
        slotReaderX.d();
        this.reader = slotReaderX;
        C3906q4 c3906q42 = new C3906q4();
        if (abstractC3818e0.getCollectingSourceInformation()) {
            c3906q42.h();
        }
        if (abstractC3818e0.e()) {
            c3906q42.g();
        }
        this.insertTable = c3906q42;
        SlotWriter slotWriterA = c3906q42.A();
        slotWriterA.K(true);
        this.writer = slotWriterA;
        this.changeListWriter = new a4.b(this, this.changes);
        SlotReader slotReaderX2 = this.insertTable.x();
        try {
            C3796b c3796bA = slotReaderX2.a(0);
            slotReaderX2.d();
            this.insertAnchor = c3796bA;
            this.insertFixups = new a4.c();
            this.errorContext = new j(this);
            h effectCoroutineContext = abstractC3818e0.getEffectCoroutineContext();
            h hVarN0 = N0();
            this.applyCoroutineContext = effectCoroutineContext.plus(hVarN0 == null ? p30.i.f60821a : hVarN0);
        } catch (Throwable th2) {
            slotReaderX2.d();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean A1(Object obj, Object obj2) {
        if (obj2 == obj) {
            return true;
        }
        C3843h4 c3843h4 = obj2 instanceof C3843h4 ? (C3843h4) obj2 : null;
        return (c3843h4 != null ? c3843h4.getWrapped() : null) == obj;
    }

    private final void B0() {
        z0();
        this.parentContext.d();
        z0();
        this.changeListWriter.l();
        H0();
        this.reader.d();
        this.forciblyRecompose = false;
        this.providersInvalid = C3789a0.p(this.providersInvalidStack.g());
    }

    private final void C0() {
        if (this.writer.getClosed()) {
            SlotWriter slotWriterA = this.insertTable.A();
            this.writer = slotWriterA;
            slotWriterA.d1();
            this.writerHasAProvider = false;
            this.providerCache = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void C1(int r11, java.lang.Object r12, int r13, java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3950x.C1(int, java.lang.Object, int, java.lang.Object):void");
    }

    private final void D0(boolean isNode, C3814d3 newPending) {
        C3921s5.j(this.pendingStack, this.pending);
        this.pending = newPending;
        this.parentStateStack.h(this.groupNodeCount);
        this.parentStateStack.h(this.rGroupIndex);
        this.parentStateStack.h(this.nodeIndex);
        if (isNode) {
            this.nodeIndex = 0;
        }
        this.groupNodeCount = 0;
        this.rGroupIndex = 0;
    }

    private final void D1(int key) {
        C1(key, null, C3868l1.INSTANCE.a(), null);
    }

    private final void E0(C3898p3 scope) {
        scope.P(this.compositionToken);
        this.observerHolder.a();
    }

    private final void E1(int key, Object dataKey) {
        C1(key, dataKey, C3868l1.INSTANCE.a(), null);
    }

    private final void F0(int expectedNodeCount, boolean inserting) {
        C3814d3 c3814d3 = (C3814d3) C3921s5.i(this.pendingStack);
        if (c3814d3 != null && !inserting) {
            c3814d3.l(c3814d3.getGroupIndex() + 1);
        }
        this.pending = c3814d3;
        this.nodeIndex = this.parentStateStack.g() + expectedNodeCount;
        this.rGroupIndex = this.parentStateStack.g();
        this.groupNodeCount = this.parentStateStack.g() + expectedNodeCount;
    }

    private final void F1(boolean isNode, Object data) {
        if (isNode) {
            this.reader.X();
            return;
        }
        if (data != null && this.reader.l() != data) {
            this.changeListWriter.c0(data);
        }
        this.reader.W();
    }

    private final l<InterfaceC3811d0, l30.j0> G0(C3898p3 scope) {
        this.observerHolder.a();
        return scope.f(this.compositionToken);
    }

    private final void H0() {
        this.changeListWriter.o();
        if (!C3921s5.e(this.pendingStack)) {
            C3804c0.c("Start/end imbalance");
        }
        l0();
    }

    private final void H1() {
        this.rGroupIndex = 0;
        this.reader = this.slotTable.x();
        D1(100);
        this.parentContext.x();
        InterfaceC3821e3 interfaceC3821e3J = this.parentContext.j();
        this.providersInvalidStack.h(C3789a0.q(this.providersInvalid));
        this.providersInvalid = X(interfaceC3821e3J);
        this.providerCache = null;
        if (!this.forceRecomposeScopes) {
            this.forceRecomposeScopes = this.parentContext.getCollectingParameterInformation();
        }
        if (!this.sourceMarkersEnabled) {
            this.sourceMarkersEnabled = this.parentContext.getCollectingSourceInformation();
        }
        if (this.sourceMarkersEnabled) {
            AbstractC3853j0<n4.h> abstractC3853j0C = n4.l.c();
            s.g(abstractC3853j0C, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            interfaceC3821e3J = interfaceC3821e3J.i(abstractC3853j0C, new StaticValueHolder(N0()));
        }
        this.rootProvider = interfaceC3821e3J;
        Set<g> set = (Set) C3895p0.b(interfaceC3821e3J, q.c());
        if (set != null) {
            set.add(F());
            this.parentContext.s(set);
        }
        D1(Long.hashCode(this.parentContext.getCompositeKeyHashCode()));
    }

    private final void I0() {
        C3906q4 c3906q4 = new C3906q4();
        if (this.sourceMarkersEnabled) {
            c3906q4.h();
        }
        if (this.parentContext.e()) {
            c3906q4.g();
        }
        this.insertTable = c3906q4;
        SlotWriter slotWriterA = c3906q4.A();
        slotWriterA.K(true);
        this.writer = slotWriterA;
    }

    private final void L1(int group, int count) {
        if (Q1(group) != count) {
            if (group < 0) {
                h0 h0Var = this.nodeCountVirtualOverrides;
                if (h0Var == null) {
                    h0Var = new h0(0, 1, null);
                    this.nodeCountVirtualOverrides = h0Var;
                }
                h0Var.r(group, count);
                return;
            }
            int[] iArr = this.nodeCountOverrides;
            if (iArr == null) {
                int[] iArr2 = new int[this.reader.getGroupsSize()];
                n.A(iArr2, -1, 0, 0, 6, null);
                this.nodeCountOverrides = iArr2;
                iArr = iArr2;
            }
            iArr[group] = count;
        }
    }

    private final void M1(int group, int newCount) {
        int iQ1 = Q1(group);
        if (iQ1 != newCount) {
            int i11 = newCount - iQ1;
            int iD = C3921s5.d(this.pendingStack) - 1;
            while (group != -1) {
                int iQ12 = Q1(group) + i11;
                L1(group, iQ12);
                int i12 = iD;
                while (true) {
                    if (-1 < i12) {
                        C3814d3 c3814d3 = (C3814d3) C3921s5.h(this.pendingStack, i12);
                        if (c3814d3 != null && c3814d3.n(group, iQ12)) {
                            iD = i12 - 1;
                            break;
                        }
                        i12--;
                    } else {
                        break;
                    }
                }
                if (group < 0) {
                    group = this.reader.getParent();
                } else if (this.reader.K(group)) {
                    return;
                } else {
                    group = this.reader.Q(group);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, z3.e3] */
    private final InterfaceC3821e3 N1(InterfaceC3821e3 parentScope, InterfaceC3821e3 currentProviders) {
        f.a<AbstractC3853j0<Object>, InterfaceC3795a6<Object>> aVarBuilder2 = parentScope.builder2();
        aVarBuilder2.putAll(currentProviders);
        ?? Build2 = aVarBuilder2.build2();
        E1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_TC_STRING_EXPIRED, C3804c0.k());
        O1(Build2);
        O1(currentProviders);
        z0();
        return Build2;
    }

    private final Object O0(SlotReader slotReader) {
        return slotReader.M(slotReader.getParent());
    }

    private final void O1(Object value) {
        a1();
        P1(value);
    }

    private final int Q0(SlotReader slotReader, int i11) {
        Object objA;
        if (!slotReader.H(i11)) {
            int iD = slotReader.D(i11);
            return (iD != 207 || (objA = slotReader.A(i11)) == null || s.e(objA, InterfaceC3901q.INSTANCE.a())) ? iD : objA.hashCode();
        }
        Object objE = slotReader.E(i11);
        if (objE == null) {
            return 0;
        }
        if (objE instanceof Enum) {
            return ((Enum) objE).ordinal();
        }
        if (objE instanceof C3799b2) {
            return 126665345;
        }
        return objE.hashCode();
    }

    private final int Q1(int group) {
        int i11;
        if (group >= 0) {
            int[] iArr = this.nodeCountOverrides;
            return (iArr == null || (i11 = iArr[group]) < 0) ? this.reader.O(group) : i11;
        }
        h0 h0Var = this.nodeCountVirtualOverrides;
        if (h0Var == null || !h0Var.a(group)) {
            return 0;
        }
        return h0Var.c(group);
    }

    private final void R0(List<l30.s<C3820e2, C3820e2>> references) throws Throwable {
        a4.b bVar;
        a4.a aVar;
        a4.b bVar2;
        a4.a aVar2;
        C3906q4 slotTable;
        C3796b anchor;
        SlotReader slotReader;
        j0<InterfaceC3821e3> j0Var;
        a4.b bVar3;
        a4.a aVar3;
        int i11;
        int i12;
        C3906q4 slotTable2;
        a4.b bVar4 = this.changeListWriter;
        a4.a aVar4 = this.lateChanges;
        a4.a aVarP = bVar4.getChangeList();
        try {
            bVar4.V(aVar4);
            this.changeListWriter.T();
            int size = references.size();
            int i13 = 0;
            int i14 = 0;
            while (i14 < size) {
                try {
                    l30.s<C3820e2, C3820e2> sVar = references.get(i14);
                    final C3820e2 c3820e2A = sVar.a();
                    C3820e2 c3820e2B = sVar.b();
                    C3796b anchor2 = c3820e2A.getAnchor();
                    int iC = c3820e2A.getSlotTable().c(anchor2);
                    IntRef intRef = new IntRef(i13, 1, null);
                    this.changeListWriter.e(intRef, anchor2);
                    if (c3820e2B == null) {
                        if (s.e(c3820e2A.getSlotTable(), this.insertTable)) {
                            p0();
                        }
                        final SlotReader slotReaderX = c3820e2A.getSlotTable().x();
                        try {
                            slotReaderX.R(iC);
                            this.changeListWriter.A(iC);
                            final a4.a aVar5 = new a4.a();
                            j1(this, null, null, null, null, new z30.a() { // from class: z3.r
                                @Override // z30.a
                                public final Object invoke() {
                                    return C3950x.S0(this.f91703a, aVar5, slotReaderX, c3820e2A);
                                }
                            }, 15, null);
                            this.changeListWriter.t(aVar5, intRef);
                            l30.j0 j0Var2 = l30.j0.f45804a;
                            slotReaderX.d();
                            i12 = size;
                            bVar2 = bVar4;
                            aVar2 = aVarP;
                            i11 = i14;
                        } finally {
                        }
                    } else {
                        C3813d2 c3813d2Q = this.parentContext.q(c3820e2B);
                        if (c3813d2Q == null || (slotTable = c3813d2Q.getSlotTable()) == null) {
                            slotTable = c3820e2B.getSlotTable();
                        }
                        if (c3813d2Q == null || (slotTable2 = c3813d2Q.getSlotTable()) == null || (anchor = slotTable2.b(0)) == null) {
                            anchor = c3820e2B.getAnchor();
                        }
                        List<? extends Object> listR = C3789a0.r(slotTable, anchor);
                        if (!listR.isEmpty()) {
                            this.changeListWriter.b(listR, intRef);
                            if (s.e(c3820e2A.getSlotTable(), this.slotTable)) {
                                int iC2 = this.slotTable.c(anchor2);
                                L1(iC2, Q1(iC2) + listR.size());
                            }
                        }
                        this.changeListWriter.c(c3813d2Q, this.parentContext, c3820e2B, c3820e2A);
                        SlotReader slotReaderX2 = slotTable.x();
                        try {
                            SlotReader slotReader2 = this.reader;
                            int[] iArr = this.nodeCountOverrides;
                            j0<InterfaceC3821e3> j0Var3 = this.providerUpdates;
                            this.nodeCountOverrides = null;
                            this.providerUpdates = null;
                            try {
                                this.reader = slotReaderX2;
                                int iC3 = slotTable.c(anchor);
                                slotReaderX2.R(iC3);
                                this.changeListWriter.A(iC3);
                                a4.a aVar6 = new a4.a();
                                a4.b bVar5 = this.changeListWriter;
                                a4.a aVarP2 = bVar5.getChangeList();
                                try {
                                    bVar5.V(aVar6);
                                    slotReader = slotReaderX2;
                                    try {
                                        a4.b bVar6 = this.changeListWriter;
                                        i11 = i14;
                                        boolean zQ = bVar6.getImplicitRootStart();
                                        i12 = size;
                                        try {
                                            bVar6.W(false);
                                            try {
                                                j0Var = j0Var3;
                                                bVar2 = bVar4;
                                                aVar2 = aVarP;
                                                aVar3 = aVarP2;
                                                bVar3 = bVar5;
                                                try {
                                                    i1(c3820e2B.getComposition(), c3820e2A.getComposition(), Integer.valueOf(slotReader.getCurrent()), c3820e2B.d(), new z30.a() { // from class: z3.s
                                                        @Override // z30.a
                                                        public final Object invoke() {
                                                            return C3950x.T0(this.f91721a, c3820e2A);
                                                        }
                                                    });
                                                    try {
                                                        bVar6.W(zQ);
                                                        try {
                                                            bVar3.V(aVar3);
                                                            this.changeListWriter.t(aVar6, intRef);
                                                            l30.j0 j0Var4 = l30.j0.f45804a;
                                                            try {
                                                                this.reader = slotReader2;
                                                                this.nodeCountOverrides = iArr;
                                                                this.providerUpdates = j0Var;
                                                                try {
                                                                    slotReader.d();
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    bVar = bVar2;
                                                                    aVar = aVar2;
                                                                    bVar.V(aVar);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                slotReader.d();
                                                                throw th;
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            this.reader = slotReader2;
                                                            this.nodeCountOverrides = iArr;
                                                            this.providerUpdates = j0Var;
                                                            throw th;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        bVar3.V(aVar3);
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    bVar6.W(zQ);
                                                    throw th;
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j0Var = j0Var3;
                                                aVar3 = aVarP2;
                                                bVar3 = bVar5;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            j0Var = j0Var3;
                                            bVar3 = bVar5;
                                            aVar3 = aVarP2;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        j0Var = j0Var3;
                                        bVar3 = bVar5;
                                        aVar3 = aVarP2;
                                        bVar3.V(aVar3);
                                        throw th;
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    j0Var = j0Var3;
                                    slotReader = slotReaderX2;
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                j0Var = j0Var3;
                                slotReader = slotReaderX2;
                            }
                        } catch (Throwable th12) {
                            th = th12;
                            slotReader = slotReaderX2;
                        }
                    }
                    this.changeListWriter.Y();
                    i14 = i11 + 1;
                    size = i12;
                    bVar4 = bVar2;
                    aVarP = aVar2;
                    i13 = 0;
                } catch (Throwable th13) {
                    th = th13;
                    bVar2 = bVar4;
                    aVar2 = aVarP;
                }
            }
            a4.b bVar7 = bVar4;
            a4.a aVar7 = aVarP;
            this.changeListWriter.h();
            this.changeListWriter.A(0);
            bVar7.V(aVar7);
        } catch (Throwable th14) {
            th = th14;
            bVar = bVar4;
            aVar = aVarP;
        }
    }

    private final void R1() {
        if (!this.nodeExpected) {
            C3804c0.c("A call to createNode(), emitNode() or useNode() expected was not expected");
        }
        this.nodeExpected = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 S0(C3950x c3950x, a4.a aVar, SlotReader slotReader, C3820e2 c3820e2) {
        a4.b bVar = c3950x.changeListWriter;
        a4.a aVarP = bVar.getChangeList();
        try {
            bVar.V(aVar);
            SlotReader slotReader2 = c3950x.reader;
            int[] iArr = c3950x.nodeCountOverrides;
            j0<InterfaceC3821e3> j0Var = c3950x.providerUpdates;
            c3950x.nodeCountOverrides = null;
            c3950x.providerUpdates = null;
            try {
                c3950x.reader = slotReader;
                a4.b bVar2 = c3950x.changeListWriter;
                boolean zQ = bVar2.getImplicitRootStart();
                try {
                    bVar2.W(false);
                    c3950x.W0(c3820e2.c(), c3820e2.getLocals(), c3820e2.getParameter(), true);
                    bVar2.W(zQ);
                    l30.j0 j0Var2 = l30.j0.f45804a;
                    bVar.V(aVarP);
                    return l30.j0.f45804a;
                } catch (Throwable th2) {
                    bVar2.W(zQ);
                    throw th2;
                }
            } finally {
                c3950x.reader = slotReader2;
                c3950x.nodeCountOverrides = iArr;
                c3950x.providerUpdates = j0Var;
            }
        } catch (Throwable th3) {
            bVar.V(aVarP);
            throw th3;
        }
    }

    private final void S1() {
        if (this.nodeExpected) {
            C3804c0.c("A call to createNode(), emitNode() or useNode() expected");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 T0(C3950x c3950x, C3820e2 c3820e2) {
        c3950x.W0(c3820e2.c(), c3820e2.getLocals(), c3820e2.getParameter(), true);
        return l30.j0.f45804a;
    }

    private final int V0(int index) {
        return (-2) - index;
    }

    private final void W0(final C3799b2<Object> content, InterfaceC3821e3 locals, final Object parameter, boolean force) {
        I(126665345, content);
        O1(parameter);
        long compositeKeyHashCode = getCompositeKeyHashCode();
        try {
            this.compositeKeyHashCode = 126665345;
            boolean z11 = false;
            if (getInserting()) {
                SlotWriter.z0(this.writer, 0, 1, null);
            }
            if (!getInserting() && !s.e(this.reader.l(), locals)) {
                z11 = true;
            }
            if (z11) {
                n1(locals);
            }
            C1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, C3804c0.g(), C3868l1.INSTANCE.a(), locals);
            this.providerCache = null;
            if (!getInserting() || force || (C3894p.isMovableContentUsageTrackingEnabled && !content.getUsed())) {
                boolean z12 = this.providersInvalid;
                this.providersInvalid = z11;
                content.c(true);
                h4.n.a(this, m.c(1436390959, true, new p() { // from class: z3.u
                    @Override // z30.p
                    public final Object invoke(Object obj, Object obj2) {
                        return C3950x.X0(content, parameter, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                    }
                }));
                this.providersInvalid = z12;
            } else {
                this.writerHasAProvider = true;
                SlotWriter slotWriter = this.writer;
                this.parentContext.n(new C3820e2(content, parameter, getComposition(), this.insertTable, slotWriter.B(slotWriter.L0(slotWriter.getParent())), u.n(), q0(), null));
            }
        } catch (Throwable th2) {
            try {
                throw e.d(th2, new z30.a() { // from class: z3.v
                    @Override // z30.a
                    public final Object invoke() {
                        return C3950x.Y0(this.f91776a);
                    }
                });
            } finally {
                z0();
                this.providerCache = null;
                this.compositeKeyHashCode = compositeKeyHashCode;
                V();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 X0(C3799b2 c3799b2, Object obj, InterfaceC3901q interfaceC3901q, int i11) {
        if (interfaceC3901q.q((i11 & 3) != 2, i11 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1436390959, i11, -1, "androidx.compose.runtime.ComposerImpl.invokeMovableContentLambda.<anonymous> (ComposerImpl.kt:2278)");
            }
            c3799b2.a().invoke(obj, interfaceC3901q, 0);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q.N();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n4.a Y0(C3950x c3950x) {
        return c3950x.s0();
    }

    private final Object c1(SlotReader slotReader, int i11) {
        return slotReader.M(i11);
    }

    private final int d1(int groupLocation, int group, int recomposeGroup, int recomposeIndex) {
        int iQ = this.reader.Q(group);
        while (iQ != recomposeGroup && !this.reader.K(iQ)) {
            iQ = this.reader.Q(iQ);
        }
        if (this.reader.K(iQ)) {
            recomposeIndex = 0;
        }
        if (iQ == group) {
            return recomposeIndex;
        }
        int iQ1 = (Q1(iQ) - this.reader.O(group)) + recomposeIndex;
        loop1: while (recomposeIndex < iQ1 && iQ != groupLocation) {
            iQ++;
            while (iQ < groupLocation) {
                int iF = this.reader.F(iQ) + iQ;
                if (groupLocation >= iF) {
                    recomposeIndex += this.reader.K(iQ) ? 1 : Q1(iQ);
                    iQ = iF;
                }
            }
            break loop1;
        }
        return recomposeIndex;
    }

    private final void f0() {
        l0();
        C3921s5.a(this.pendingStack);
        this.parentStateStack.a();
        this.entersStack.a();
        this.providersInvalidStack.a();
        this.providerUpdates = null;
        this.insertFixups.a();
        this.compositeKeyHashCode = 0;
        this.childrenComposing = 0;
        this.nodeExpected = false;
        this.inserting = false;
        this.reusing = false;
        this.isComposing = false;
        this.forciblyRecompose = false;
        this.reusingGroup = -1;
        if (!this.reader.getClosed()) {
            this.reader.d();
        }
        if (this.writer.getClosed()) {
            return;
        }
        I0();
    }

    private final int g1(int group) {
        int iQ = this.reader.Q(group) + 1;
        int i11 = 0;
        while (iQ < group) {
            if (!this.reader.H(iQ)) {
                i11++;
            }
            iQ += this.reader.F(iQ);
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0005, B:5:0x0010, B:7:0x0022, B:11:0x002c, B:10:0x0028, B:14:0x0033, B:16:0x0039, B:18:0x003f), top: B:23:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final <R> R i1(kotlin.InterfaceC3944w0 r7, kotlin.InterfaceC3944w0 r8, java.lang.Integer r9, java.util.List<? extends l30.s<kotlin.C3898p3, ? extends java.lang.Object>> r10, z30.a<? extends R> r11) {
        /*
            r6 = this;
            boolean r0 = r6.isComposing
            int r1 = r6.nodeIndex
            r2 = 1
            r6.isComposing = r2     // Catch: java.lang.Throwable -> L26
            r2 = 0
            r6.nodeIndex = r2     // Catch: java.lang.Throwable -> L26
            int r3 = r10.size()     // Catch: java.lang.Throwable -> L26
        Le:
            if (r2 >= r3) goto L2f
            java.lang.Object r4 = r10.get(r2)     // Catch: java.lang.Throwable -> L26
            l30.s r4 = (l30.s) r4     // Catch: java.lang.Throwable -> L26
            java.lang.Object r5 = r4.a()     // Catch: java.lang.Throwable -> L26
            z3.p3 r5 = (kotlin.C3898p3) r5     // Catch: java.lang.Throwable -> L26
            java.lang.Object r4 = r4.b()     // Catch: java.lang.Throwable -> L26
            if (r4 == 0) goto L28
            r6.I1(r5, r4)     // Catch: java.lang.Throwable -> L26
            goto L2c
        L26:
            r7 = move-exception
            goto L48
        L28:
            r4 = 0
            r6.I1(r5, r4)     // Catch: java.lang.Throwable -> L26
        L2c:
            int r2 = r2 + 1
            goto Le
        L2f:
            if (r7 == 0) goto L3f
            if (r9 == 0) goto L38
            int r9 = r9.intValue()     // Catch: java.lang.Throwable -> L26
            goto L39
        L38:
            r9 = -1
        L39:
            java.lang.Object r7 = r7.m(r8, r9, r11)     // Catch: java.lang.Throwable -> L26
            if (r7 != 0) goto L43
        L3f:
            java.lang.Object r7 = r11.invoke()     // Catch: java.lang.Throwable -> L26
        L43:
            r6.isComposing = r0
            r6.nodeIndex = r1
            return r7
        L48:
            r6.isComposing = r0
            r6.nodeIndex = r1
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3950x.i1(z3.w0, z3.w0, java.lang.Integer, java.util.List, z30.a):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void j0() {
        /*
            r4 = this;
            boolean r0 = r4.getInserting()
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl"
            if (r0 == 0) goto L20
            z3.p3 r0 = new z3.p3
            z3.h0 r2 = r4.getComposition()
            kotlin.jvm.internal.s.g(r2, r1)
            r0.<init>(r2)
            java.util.ArrayList<z3.p3> r1 = r4.invalidateStack
            kotlin.C3921s5.j(r1, r0)
            r4.P1(r0)
            r4.E0(r0)
            return
        L20:
            java.util.List<z3.p1> r0 = r4.invalidations
            z3.p4 r2 = r4.reader
            int r2 = r2.getParent()
            z3.p1 r0 = kotlin.C3789a0.n(r0, r2)
            z3.p4 r2 = r4.reader
            java.lang.Object r2 = r2.L()
            z3.q$a r3 = kotlin.InterfaceC3901q.INSTANCE
            java.lang.Object r3 = r3.a()
            boolean r3 = kotlin.jvm.internal.s.e(r2, r3)
            if (r3 == 0) goto L4e
            z3.p3 r2 = new z3.p3
            z3.h0 r3 = r4.getComposition()
            kotlin.jvm.internal.s.g(r3, r1)
            r2.<init>(r3)
            r4.P1(r2)
            goto L55
        L4e:
            java.lang.String r1 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            kotlin.jvm.internal.s.g(r2, r1)
            z3.p3 r2 = (kotlin.C3898p3) r2
        L55:
            r1 = 0
            r3 = 1
            if (r0 != 0) goto L67
            boolean r0 = r2.l()
            if (r0 == 0) goto L62
            r2.G(r1)
        L62:
            if (r0 == 0) goto L65
            goto L67
        L65:
            r0 = r1
            goto L68
        L67:
            r0 = r3
        L68:
            r2.I(r0)
            java.util.ArrayList<z3.p3> r0 = r4.invalidateStack
            kotlin.C3921s5.j(r0, r2)
            r4.E0(r2)
            boolean r0 = r2.m()
            if (r0 == 0) goto L93
            r2.H(r1)
            r2.L(r3)
            a4.b r0 = r4.changeListWriter
            r0.Z(r2)
            boolean r0 = r4.reusing
            if (r0 != 0) goto L93
            boolean r0 = r2.r()
            if (r0 == 0) goto L93
            r4.reusing = r3
            r2.K(r3)
        L93:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3950x.j0():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object j1(C3950x c3950x, InterfaceC3944w0 interfaceC3944w0, InterfaceC3944w0 interfaceC3944w02, Integer num, List list, z30.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC3944w0 = null;
        }
        if ((i11 & 2) != 0) {
            interfaceC3944w02 = null;
        }
        if ((i11 & 4) != 0) {
            num = null;
        }
        if ((i11 & 8) != 0) {
            list = u.n();
        }
        return c3950x.i1(interfaceC3944w0, interfaceC3944w02, num, list, aVar);
    }

    private final void k1() {
        boolean z11 = this.isComposing;
        this.isComposing = true;
        int parent = this.reader.getParent();
        int iF = this.reader.F(parent) + parent;
        int i11 = this.nodeIndex;
        long compositeKeyHashCode = getCompositeKeyHashCode();
        int i12 = this.groupNodeCount;
        int i13 = this.rGroupIndex;
        C3896p1 c3896p1Y = C3789a0.y(this.invalidations, this.reader.getCurrent(), iF);
        boolean z12 = false;
        int i14 = parent;
        while (c3896p1Y != null) {
            int location = c3896p1Y.getLocation();
            C3898p3 scope = c3896p1Y.getScope();
            C3789a0.E(this.invalidations, location);
            if (c3896p1Y.d()) {
                this.reader.R(location);
                int current = this.reader.getCurrent();
                o1(i14, current, parent);
                this.nodeIndex = d1(location, current, parent, i11);
                this.rGroupIndex = g1(current);
                this.compositeKeyHashCode = o0(this.reader.Q(current), parent, compositeKeyHashCode);
                this.providerCache = null;
                scope.e(this);
                this.providerCache = null;
                this.reader.S(parent);
                z12 = true;
                i14 = current;
            } else {
                C3921s5.j(this.invalidateStack, scope);
                this.observerHolder.a();
                scope.B();
                C3921s5.i(this.invalidateStack);
            }
            c3896p1Y = C3789a0.y(this.invalidations, this.reader.getCurrent(), iF);
        }
        if (z12) {
            o1(i14, parent, parent);
            this.reader.U();
            int iQ1 = Q1(parent);
            this.nodeIndex = i11 + iQ1;
            this.groupNodeCount = i12 + iQ1;
            this.rGroupIndex = i13;
        } else {
            y1();
        }
        this.compositeKeyHashCode = compositeKeyHashCode;
        this.isComposing = z11;
    }

    private final void l0() {
        this.pending = null;
        this.nodeIndex = 0;
        this.groupNodeCount = 0;
        this.compositeKeyHashCode = 0L;
        this.nodeExpected = false;
        this.changeListWriter.U();
        C3921s5.a(this.invalidateStack);
        m0();
    }

    private final void l1() {
        r1(this.reader.getCurrent());
        this.changeListWriter.R();
    }

    private final void m0() {
        this.nodeCountOverrides = null;
        this.nodeCountVirtualOverrides = null;
    }

    private final void m1(C3796b anchor) {
        if (this.insertFixups.e()) {
            this.changeListWriter.u(anchor, this.insertTable);
        } else {
            this.changeListWriter.v(anchor, this.insertTable, this.insertFixups);
            this.insertFixups = new a4.c();
        }
    }

    private final void n1(InterfaceC3821e3 providers) {
        j0<InterfaceC3821e3> j0Var = this.providerUpdates;
        if (j0Var == null) {
            j0Var = new j0<>(0, 1, null);
            this.providerUpdates = j0Var;
        }
        j0Var.r(this.reader.getCurrent(), providers);
    }

    private final long o0(int group, int recomposeGroup, long recomposeKey) {
        long jRotateLeft;
        long jRotateLeft2 = 0;
        int i11 = 3;
        int i12 = 0;
        while (group >= 0) {
            if (group == recomposeGroup) {
                jRotateLeft = Long.rotateLeft(recomposeKey, i12);
            } else {
                int iQ0 = Q0(this.reader, group);
                if (iQ0 == 126665345) {
                    jRotateLeft = Long.rotateLeft(iQ0, i12);
                } else {
                    jRotateLeft2 = (jRotateLeft2 ^ Long.rotateLeft(iQ0, i11)) ^ Long.rotateLeft(this.reader.H(group) ? 0 : g1(group), i12);
                    i11 = (i11 + 6) % 64;
                    i12 = (i12 + 6) % 64;
                    group = this.reader.Q(group);
                }
            }
            return jRotateLeft ^ jRotateLeft2;
        }
        return jRotateLeft2;
    }

    private final void o1(int oldGroup, int newGroup, int commonRoot) {
        SlotReader slotReader = this.reader;
        int iC = C3789a0.C(slotReader, oldGroup, newGroup, commonRoot);
        while (oldGroup > 0 && oldGroup != iC) {
            if (slotReader.K(oldGroup)) {
                this.changeListWriter.B();
            }
            oldGroup = slotReader.Q(oldGroup);
        }
        x0(newGroup, iC);
    }

    private final void p0() {
        if (!this.writer.getClosed()) {
            C3804c0.c("Check failed");
        }
        I0();
    }

    private final int p1() {
        return this.rGroupIndex - 1;
    }

    private final InterfaceC3821e3 q0() {
        InterfaceC3821e3 interfaceC3821e3 = this.providerCache;
        return interfaceC3821e3 != null ? interfaceC3821e3 : r0(this.reader.getParent());
    }

    private final void q1() {
        if (this.slotTable.j()) {
            getComposition().a0();
            a4.a aVar = new a4.a();
            this.deferredChanges = aVar;
            SlotReader slotReaderX = this.slotTable.x();
            try {
                this.reader = slotReaderX;
                a4.b bVar = this.changeListWriter;
                a4.a aVarP = bVar.getChangeList();
                try {
                    bVar.V(aVar);
                    r1(0);
                    this.changeListWriter.N();
                    bVar.V(aVarP);
                    l30.j0 j0Var = l30.j0.f45804a;
                } catch (Throwable th2) {
                    bVar.V(aVarP);
                    throw th2;
                }
            } finally {
                slotReaderX.d();
            }
        }
    }

    private final InterfaceC3821e3 r0(int group) {
        InterfaceC3821e3 interfaceC3821e3B;
        if (getInserting() && this.writerHasAProvider) {
            int parent = this.writer.getParent();
            while (parent > 0) {
                if (this.writer.j0(parent) == 202 && s.e(this.writer.k0(parent), C3804c0.g())) {
                    Object objH0 = this.writer.h0(parent);
                    s.g(objH0, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                    InterfaceC3821e3 interfaceC3821e3 = (InterfaceC3821e3) objH0;
                    this.providerCache = interfaceC3821e3;
                    return interfaceC3821e3;
                }
                parent = this.writer.L0(parent);
            }
        }
        if (this.reader.getGroupsSize() > 0) {
            while (group > 0) {
                if (this.reader.D(group) == 202 && s.e(this.reader.E(group), C3804c0.g())) {
                    j0<InterfaceC3821e3> j0Var = this.providerUpdates;
                    if (j0Var == null || (interfaceC3821e3B = j0Var.b(group)) == null) {
                        Object objA = this.reader.A(group);
                        s.g(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
                        interfaceC3821e3B = (InterfaceC3821e3) objA;
                    }
                    this.providerCache = interfaceC3821e3B;
                    return interfaceC3821e3B;
                }
                group = this.reader.Q(group);
            }
        }
        InterfaceC3821e3 interfaceC3821e32 = this.rootProvider;
        this.providerCache = interfaceC3821e32;
        return interfaceC3821e32;
    }

    private final void r1(int groupBeingRemoved) {
        boolean zK = this.reader.K(groupBeingRemoved);
        if (zK) {
            this.changeListWriter.i();
            this.changeListWriter.x(this.reader.M(groupBeingRemoved));
        }
        v1(this, groupBeingRemoved, groupBeingRemoved, zK, 0);
        this.changeListWriter.i();
        if (zK) {
            this.changeListWriter.B();
        }
    }

    private final n4.a s0() {
        if (!this.parentContext.m()) {
            return null;
        }
        List listC = u.c();
        listC.addAll(n4.c.c(this.writer, null, 0, null, 7, null));
        listC.addAll(n4.c.a(this.reader));
        listC.addAll(e1());
        return new n4.a(u.a(listC));
    }

    private static final C3820e2 s1(C3950x c3950x, int i11, List<C3820e2> list) {
        Object objE = c3950x.reader.E(i11);
        s.g(objE, "null cannot be cast to non-null type androidx.compose.runtime.MovableContent<kotlin.Any?>");
        C3799b2 c3799b2 = (C3799b2) objE;
        Object objC = c3950x.reader.C(i11, 0);
        C3796b c3796bA = c3950x.reader.a(i11);
        int iF = c3950x.reader.F(i11) + i11;
        ArrayList arrayList = new ArrayList();
        List<C3896p1> list2 = c3950x.invalidations;
        for (int iW = C3789a0.w(list2, i11); iW < list2.size(); iW++) {
            C3896p1 c3896p1 = list2.get(iW);
            if (c3896p1.getLocation() >= iF) {
                break;
            }
            arrayList.add(z.a(c3896p1.getScope(), c3896p1.getInstances()));
        }
        return new C3820e2(c3799b2, objC, c3950x.getComposition(), c3950x.slotTable, c3796bA, arrayList, c3950x.r0(i11), list);
    }

    private static final C3820e2 t1(C3950x c3950x, int i11) {
        int iD = c3950x.reader.D(i11);
        Object objE = c3950x.reader.E(i11);
        ArrayList arrayList = null;
        if (iD != 126665345 || !(objE instanceof C3799b2)) {
            return null;
        }
        if (c3950x.reader.e(i11)) {
            ArrayList arrayList2 = new ArrayList();
            u1(c3950x, arrayList2, i11);
            if (!arrayList2.isEmpty()) {
                arrayList = arrayList2;
            }
        }
        return s1(c3950x, i11, arrayList);
    }

    private static final void u1(C3950x c3950x, List<C3820e2> list, int i11) {
        int iF = c3950x.reader.F(i11) + i11;
        int iF2 = i11 + 1;
        while (iF2 < iF) {
            if (c3950x.reader.G(iF2)) {
                C3820e2 c3820e2T1 = t1(c3950x, iF2);
                if (c3820e2T1 != null) {
                    list.add(c3820e2T1);
                }
            } else if (c3950x.reader.e(iF2)) {
                u1(c3950x, list, iF2);
            }
            iF2 += c3950x.reader.F(iF2);
        }
    }

    private final void v0(t0<Object, Object> invalidationsRequested, p<? super InterfaceC3901q, ? super Integer, l30.j0> content) {
        if (this.isComposing) {
            C3804c0.c("Reentrant composition is not supported");
        }
        this.observerHolder.a();
        a0 a0Var = a0.f34257a;
        Object objA = a0Var.a("Compose:recompose");
        try {
            this.compositionToken = Long.hashCode(androidx.compose.runtime.snapshots.j.K().getSnapshotId());
            this.providerUpdates = null;
            K1(invalidationsRequested);
            this.nodeIndex = 0;
            this.isComposing = true;
            try {
                H1();
                Object objA1 = a1();
                if (objA1 != content && content != null) {
                    P1(content);
                }
                c cVar = this.derivedStateObserver;
                b4.c<InterfaceC3790a1> cVarC = C3837g5.c();
                try {
                    cVarC.b(cVar);
                    if (content != null) {
                        E1(200, C3804c0.h());
                        h4.n.a(this, content);
                        z0();
                    } else if ((!this.forciblyRecompose && !this.providersInvalid) || objA1 == null || s.e(objA1, InterfaceC3901q.INSTANCE.a())) {
                        w1();
                    } else {
                        E1(200, C3804c0.h());
                        h4.n.a(this, (p) u0.f(objA1, 2));
                        z0();
                    }
                    cVarC.r(cVarC.getSize() - 1);
                    B0();
                    this.isComposing = false;
                    this.invalidations.clear();
                    p0();
                    l30.j0 j0Var = l30.j0.f45804a;
                    a0Var.b(objA);
                } catch (Throwable th2) {
                    cVarC.r(cVarC.getSize() - 1);
                    throw th2;
                }
            } finally {
            }
        } catch (Throwable th3) {
            a0.f34257a.b(objA);
            throw th3;
        }
    }

    private static final int v1(C3950x c3950x, int i11, int i12, boolean z11, int i13) {
        SlotReader slotReader = c3950x.reader;
        if (!slotReader.G(i12)) {
            if (!slotReader.e(i12)) {
                if (slotReader.K(i12)) {
                    return 1;
                }
                return slotReader.O(i12);
            }
            int iF = slotReader.F(i12) + i12;
            int iV1 = 0;
            for (int iF2 = i12 + 1; iF2 < iF; iF2 += slotReader.F(iF2)) {
                boolean zK = slotReader.K(iF2);
                if (zK) {
                    c3950x.changeListWriter.i();
                    c3950x.changeListWriter.x(slotReader.M(iF2));
                }
                iV1 += v1(c3950x, i11, iF2, zK || z11, zK ? 0 : i13 + iV1);
                if (zK) {
                    c3950x.changeListWriter.i();
                    c3950x.changeListWriter.B();
                }
            }
            if (slotReader.K(i12)) {
                return 1;
            }
            return iV1;
        }
        int iD = slotReader.D(i12);
        Object objE = slotReader.E(i12);
        if (iD == 126665345 && (objE instanceof C3799b2)) {
            C3820e2 c3820e2T1 = t1(c3950x, i12);
            if (c3820e2T1 != null) {
                c3950x.parentContext.c(c3820e2T1);
                c3950x.changeListWriter.M();
                c3950x.changeListWriter.O(c3950x.getComposition(), c3950x.parentContext, c3820e2T1);
            }
            if (!z11 || i12 == i11) {
                return slotReader.O(i12);
            }
            c3950x.changeListWriter.j(i13, i12);
            return 0;
        }
        if (iD != 206 || !s.e(objE, C3804c0.l())) {
            if (slotReader.K(i12)) {
                return 1;
            }
            return slotReader.O(i12);
        }
        Object objC = slotReader.C(i12, 0);
        C3843h4 c3843h4 = objC instanceof C3843h4 ? (C3843h4) objC : null;
        InterfaceC3836g4 wrapped = c3843h4 != null ? c3843h4.getWrapped() : null;
        a aVar = wrapped instanceof a ? (a) wrapped : null;
        if (aVar != null) {
            for (C3950x c3950x2 : aVar.getRef().B()) {
                c3950x2.q1();
                c3950x.parentContext.v(c3950x2.getComposition());
            }
        }
        return slotReader.O(i12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n4.a w0(C3950x c3950x) {
        return c3950x.s0();
    }

    private final void x0(int group, int nearestCommonRoot) {
        if (group <= 0 || group == nearestCommonRoot) {
            return;
        }
        x0(this.reader.Q(group), nearestCommonRoot);
        if (this.reader.K(group)) {
            this.changeListWriter.x(c1(this.reader, group));
        }
    }

    private final void x1() {
        this.groupNodeCount += this.reader.T();
    }

    private final void y0(boolean isNode) {
        long jRotateRight;
        long j11;
        int iW;
        List<C3917s1> list;
        List<C3917s1> list2;
        long jRotateRight2;
        long j12;
        int iE = this.parentStateStack.e() - 1;
        if (getInserting()) {
            int parent = this.writer.getParent();
            int iJ0 = this.writer.j0(parent);
            Object objK0 = this.writer.k0(parent);
            Object objH0 = this.writer.h0(parent);
            if (objK0 != null) {
                int iOrdinal = objK0 instanceof Enum ? ((Enum) objK0).ordinal() : objK0.hashCode();
                jRotateRight2 = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3);
                j12 = iOrdinal;
            } else if (objH0 == null || iJ0 != 207 || s.e(objH0, InterfaceC3901q.INSTANCE.a())) {
                jRotateRight2 = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3);
                j12 = iJ0;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(((long) objH0.hashCode()) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight2 ^ j12, 3);
        } else {
            int parent2 = this.reader.getParent();
            int iD = this.reader.D(parent2);
            Object objE = this.reader.E(parent2);
            Object objA = this.reader.A(parent2);
            if (objE != null) {
                int iOrdinal2 = objE instanceof Enum ? ((Enum) objE).ordinal() : objE.hashCode();
                jRotateRight = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) 0), 3);
                j11 = iOrdinal2;
            } else if (objA == null || iD != 207 || s.e(objA, InterfaceC3901q.INSTANCE.a())) {
                jRotateRight = Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3);
                j11 = iD;
            } else {
                this.compositeKeyHashCode = Long.rotateRight(((long) objA.hashCode()) ^ Long.rotateRight(getCompositeKeyHashCode() ^ ((long) iE), 3), 3);
            }
            this.compositeKeyHashCode = Long.rotateRight(jRotateRight ^ j11, 3);
        }
        int i11 = this.groupNodeCount;
        C3814d3 c3814d3 = this.pending;
        if (c3814d3 != null && c3814d3.b().size() > 0) {
            List<C3917s1> listB = c3814d3.b();
            List<C3917s1> listF = c3814d3.f();
            Set setE = l4.b.e(listF);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size = listF.size();
            int size2 = listB.size();
            int i12 = 0;
            int i13 = 0;
            int iO = 0;
            while (i12 < size2) {
                C3917s1 c3917s1 = listB.get(i12);
                if (setE.contains(c3917s1)) {
                    list = listB;
                    if (!linkedHashSet.contains(c3917s1)) {
                        if (i13 < size) {
                            C3917s1 c3917s12 = listF.get(i13);
                            if (c3917s12 != c3917s1) {
                                int iG = c3814d3.g(c3917s12);
                                linkedHashSet.add(c3917s12);
                                if (iG != iO) {
                                    int iO2 = c3814d3.o(c3917s12);
                                    list2 = listF;
                                    this.changeListWriter.y(c3814d3.getStartIndex() + iG, iO + c3814d3.getStartIndex(), iO2);
                                    c3814d3.j(iG, iO, iO2);
                                } else {
                                    list2 = listF;
                                }
                            } else {
                                list2 = listF;
                                i12++;
                            }
                            i13++;
                            iO += c3814d3.o(c3917s12);
                            listB = list;
                            listF = list2;
                        }
                    }
                    listB = list;
                } else {
                    this.changeListWriter.S(c3814d3.g(c3917s1) + c3814d3.getStartIndex(), c3917s1.getNodes());
                    c3814d3.n(c3917s1.getLocation(), 0);
                    this.changeListWriter.z(c3917s1.getLocation());
                    this.reader.R(c3917s1.getLocation());
                    l1();
                    this.reader.T();
                    list = listB;
                    C3789a0.F(this.invalidations, c3917s1.getLocation(), c3917s1.getLocation() + this.reader.F(c3917s1.getLocation()));
                }
                i12++;
                listB = list;
            }
            this.changeListWriter.i();
            if (listB.size() > 0) {
                this.changeListWriter.z(this.reader.m());
                this.reader.U();
            }
        }
        boolean inserting = getInserting();
        if (!inserting && (iW = this.reader.w()) > 0) {
            this.changeListWriter.a0(iW);
        }
        int i14 = this.nodeIndex;
        while (!this.reader.I()) {
            int current = this.reader.getCurrent();
            l1();
            this.changeListWriter.S(i14, this.reader.T());
            C3789a0.F(this.invalidations, current, this.reader.getCurrent());
        }
        if (inserting) {
            if (isNode) {
                this.insertFixups.c();
                i11 = 1;
            }
            this.reader.f();
            int parent3 = this.writer.getParent();
            this.writer.S();
            if (!this.reader.t()) {
                int iV0 = V0(parent3);
                this.writer.T();
                this.writer.K(true);
                m1(this.insertAnchor);
                this.inserting = false;
                if (!this.slotTable.isEmpty()) {
                    L1(iV0, 0);
                    M1(iV0, i11);
                }
            }
        } else {
            if (isNode) {
                this.changeListWriter.B();
            }
            this.changeListWriter.g();
            int parent4 = this.reader.getParent();
            if (i11 != Q1(parent4)) {
                M1(parent4, i11);
            }
            if (isNode) {
                i11 = 1;
            }
            this.reader.g();
            this.changeListWriter.i();
        }
        F0(i11, inserting);
    }

    private final void y1() {
        this.groupNodeCount = this.reader.v();
        this.reader.U();
    }

    private final void z0() {
        y0(false);
    }

    private final List<ComposeStackTraceFrame> z1(int group, Integer dataOffset) {
        SlotReader slotReaderX = this.slotTable.x();
        try {
            return n4.c.g(slotReaderX, group, dataOffset);
        } finally {
            slotReaderX.d();
        }
    }

    @Override // kotlin.InterfaceC3901q
    public void A() {
        this.forceRecomposeScopes = true;
        this.sourceMarkersEnabled = true;
        this.slotTable.h();
        this.insertTable.h();
        this.writer.B1();
    }

    public final void A0() {
        if (!(!this.isComposing && this.reusingGroup == 100)) {
            C3828f3.a("Cannot disable reuse from root if it was caused by other groups");
        }
        this.reusingGroup = -1;
        this.reusing = false;
    }

    @Override // kotlin.InterfaceC3901q
    public InterfaceC3884n3 B() {
        return L0();
    }

    public final n4.a B1(final Object value) {
        List listN;
        ObjectLocation objectLocationD = n4.c.d(this.slotTable, new l() { // from class: z3.w
            @Override // z30.l
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C3950x.A1(value, obj));
            }
        });
        if (objectLocationD == null || (listN = u.P0(z1(objectLocationD.getGroup(), objectLocationD.getDataOffset()), e1())) == null) {
            listN = u.n();
        }
        return new n4.a(listN);
    }

    @Override // kotlin.InterfaceC3901q
    public void C() {
        if (this.reusing && this.reader.getParent() == this.reusingGroup) {
            this.reusingGroup = -1;
            this.reusing = false;
        }
        y0(false);
    }

    @Override // kotlin.InterfaceC3901q
    public void D(int key) {
        C1(key, null, C3868l1.INSTANCE.a(), null);
    }

    @Override // kotlin.InterfaceC3901q
    public Object E() {
        return b1();
    }

    @Override // kotlin.InterfaceC3901q
    public g F() {
        g gVar = this._compositionData;
        if (gVar != null) {
            return gVar;
        }
        C3832g0 c3832g0 = new C3832g0(getComposition());
        this._compositionData = c3832g0;
        return c3832g0;
    }

    @Override // kotlin.InterfaceC3901q
    public boolean G(Object value) {
        if (a1() == value) {
            return false;
        }
        P1(value);
        return true;
    }

    public final void G1() {
        this.reusingGroup = 100;
        this.reusing = true;
    }

    @Override // kotlin.InterfaceC3901q
    public void H() {
        C1(-127, null, C3868l1.INSTANCE.a(), null);
    }

    @Override // kotlin.InterfaceC3901q
    public void I(int key, Object dataKey) {
        C1(key, dataKey, C3868l1.INSTANCE.a(), null);
    }

    public final boolean I1(C3898p3 scope, Object instance) {
        C3796b anchor = scope.getAnchor();
        if (anchor == null) {
            return false;
        }
        int iD = anchor.d(this.reader.getTable());
        if (!this.isComposing || iD < this.reader.getCurrent()) {
            return false;
        }
        C3789a0.A(this.invalidations, iD, scope, instance);
        return true;
    }

    @Override // kotlin.InterfaceC3901q
    public void J() {
        C1(R.styleable.AppCompatTheme_windowMinWidthMinor, null, C3868l1.INSTANCE.c(), null);
        this.nodeExpected = true;
    }

    public final boolean J0() {
        return this.childrenComposing > 0;
    }

    public final void J1(Object value) {
        boolean z11 = value instanceof InterfaceC3836g4;
        Object obj = value;
        if (z11) {
            C3843h4 c3843h4 = new C3843h4((InterfaceC3836g4) value, p1());
            if (getInserting()) {
                this.changeListWriter.P(c3843h4);
            }
            this.abandonSet.add(value);
            obj = c3843h4;
        }
        P1(obj);
    }

    @Override // kotlin.InterfaceC3901q
    public void K(int key, Object dataKey) {
        if (!getInserting() && this.reader.n() == key && !s.e(this.reader.l(), dataKey) && this.reusingGroup < 0) {
            this.reusingGroup = this.reader.getCurrent();
            this.reusing = true;
        }
        C1(key, null, C3868l1.INSTANCE.a(), dataKey);
    }

    /* JADX INFO: renamed from: K0, reason: from getter */
    public C3839h0 getComposition() {
        return this.composition;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void K1(f2.t0<java.lang.Object, java.lang.Object> r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.util.List<z3.p1> r2 = r0.invalidations
            int r2 = kotlin.collections.u.p(r2)
        La:
            r3 = -1
            if (r3 >= r2) goto L3f
            java.util.List<z3.p1> r3 = r0.invalidations
            java.lang.Object r3 = r3.get(r2)
            z3.p1 r3 = (kotlin.C3896p1) r3
            z3.p3 r4 = r3.getScope()
            z3.b r4 = r4.getAnchor()
            if (r4 == 0) goto L37
            boolean r5 = r4.b()
            if (r5 == 0) goto L37
            int r5 = r3.getLocation()
            int r6 = r4.getLocation()
            if (r5 == r6) goto L3c
            int r4 = r4.getLocation()
            r3.f(r4)
            goto L3c
        L37:
            java.util.List<z3.p1> r3 = r0.invalidations
            r3.remove(r2)
        L3c:
            int r2 = r2 + (-1)
            goto La
        L3f:
            java.lang.Object[] r2 = r1.keys
            java.lang.Object[] r3 = r1.values
            long[] r1 = r1.metadata
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto La2
            r6 = 0
        L4b:
            r7 = r1[r6]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L9d
            int r9 = r6 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r9 = 8 - r9
            r11 = 0
        L65:
            if (r11 >= r9) goto L9b
            r12 = 255(0xff, double:1.26E-321)
            long r12 = r12 & r7
            r14 = 128(0x80, double:6.3E-322)
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 >= 0) goto L97
            int r12 = r6 << 3
            int r12 = r12 + r11
            r13 = r2[r12]
            r12 = r3[r12]
            java.lang.String r14 = "null cannot be cast to non-null type androidx.compose.runtime.RecomposeScopeImpl"
            kotlin.jvm.internal.s.g(r13, r14)
            z3.p3 r13 = (kotlin.C3898p3) r13
            z3.b r14 = r13.getAnchor()
            if (r14 == 0) goto L97
            int r14 = r14.getLocation()
            java.util.List<z3.p1> r15 = r0.invalidations
            z3.l4 r5 = kotlin.C3871l4.f91602a
            if (r12 != r5) goto L8f
            r12 = 0
        L8f:
            z3.p1 r5 = new z3.p1
            r5.<init>(r13, r14, r12)
            r15.add(r5)
        L97:
            long r7 = r7 >> r10
            int r11 = r11 + 1
            goto L65
        L9b:
            if (r9 != r10) goto La2
        L9d:
            if (r6 == r4) goto La2
            int r6 = r6 + 1
            goto L4b
        La2:
            java.util.List<z3.p1> r1 = r0.invalidations
            java.util.Comparator r2 = kotlin.C3789a0.i()
            kotlin.collections.u.C(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3950x.K1(f2.t0):void");
    }

    @Override // kotlin.InterfaceC3901q
    public void L(C3877m3<?> value) {
        InterfaceC3795a6<?> interfaceC3795a6;
        InterfaceC3821e3 interfaceC3821e3Q0 = q0();
        E1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, C3804c0.j());
        Object objE = E();
        if (s.e(objE, InterfaceC3901q.INSTANCE.a())) {
            interfaceC3795a6 = null;
        } else {
            s.g(objE, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            interfaceC3795a6 = (InterfaceC3795a6) objE;
        }
        AbstractC3853j0<?> abstractC3853j0B = value.b();
        s.g(abstractC3853j0B, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        s.g(value, "null cannot be cast to non-null type androidx.compose.runtime.ProvidedValue<kotlin.Any?>");
        InterfaceC3795a6<?> interfaceC3795a6B = abstractC3853j0B.b(value, interfaceC3795a6);
        boolean zE = s.e(interfaceC3795a6B, interfaceC3795a6);
        if (!zE) {
            w(interfaceC3795a6B);
        }
        boolean z11 = true;
        boolean z12 = false;
        if (getInserting()) {
            if (value.getCanOverride() || !C3895p0.a(interfaceC3821e3Q0, abstractC3853j0B)) {
                interfaceC3821e3Q0 = interfaceC3821e3Q0.i(abstractC3853j0B, interfaceC3795a6B);
            }
            this.writerHasAProvider = true;
        } else {
            SlotReader slotReader = this.reader;
            Object objA = slotReader.A(slotReader.getCurrent());
            s.g(objA, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC3821e3 interfaceC3821e3 = (InterfaceC3821e3) objA;
            if (!(k() && zE) && (value.getCanOverride() || !C3895p0.a(interfaceC3821e3Q0, abstractC3853j0B))) {
                interfaceC3821e3Q0 = interfaceC3821e3Q0.i(abstractC3853j0B, interfaceC3795a6B);
            } else if ((zE && !this.providersInvalid) || !this.providersInvalid) {
                interfaceC3821e3Q0 = interfaceC3821e3;
            }
            if (!this.reusing && interfaceC3821e3 == interfaceC3821e3Q0) {
                z11 = false;
            }
            z12 = z11;
        }
        if (z12 && !getInserting()) {
            n1(interfaceC3821e3Q0);
        }
        this.providersInvalidStack.h(C3789a0.q(this.providersInvalid));
        this.providersInvalid = z12;
        this.providerCache = interfaceC3821e3Q0;
        C1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, C3804c0.g(), C3868l1.INSTANCE.a(), interfaceC3821e3Q0);
    }

    public final C3898p3 L0() {
        ArrayList<C3898p3> arrayList = this.invalidateStack;
        if (this.childrenComposing == 0 && C3921s5.f(arrayList)) {
            return (C3898p3) C3921s5.g(arrayList);
        }
        return null;
    }

    @Override // kotlin.InterfaceC3901q
    public <T> void M(z30.a<? extends T> factory) {
        R1();
        if (!getInserting()) {
            C3804c0.c("createNode() can only be called when inserting");
        }
        int iC = this.parentStateStack.c();
        SlotWriter slotWriter = this.writer;
        C3796b c3796bB = slotWriter.B(slotWriter.getParent());
        this.groupNodeCount++;
        this.insertFixups.b(factory, iC, c3796bB);
    }

    /* JADX INFO: renamed from: M0, reason: from getter */
    public final a4.a getDeferredChanges() {
        return this.deferredChanges;
    }

    @Override // kotlin.InterfaceC3901q
    public void N() {
        if (!(this.groupNodeCount == 0)) {
            C3804c0.c("No nodes can be emitted before calling skipAndEndGroup");
        }
        if (getInserting()) {
            return;
        }
        C3898p3 c3898p3L0 = L0();
        if (c3898p3L0 != null) {
            c3898p3L0.C();
        }
        if (this.invalidations.isEmpty()) {
            y1();
        } else {
            k1();
        }
    }

    public final j N0() {
        if (this.parentContext.m()) {
            return this.errorContext;
        }
        return null;
    }

    @Override // kotlin.InterfaceC3901q
    public void O() {
        z0();
        z0();
        this.providersInvalid = C3789a0.p(this.providersInvalidStack.g());
        this.providerCache = null;
    }

    @Override // kotlin.InterfaceC3901q
    public boolean P() {
        C3898p3 c3898p3L0;
        return !k() || this.providersInvalid || ((c3898p3L0 = L0()) != null && c3898p3L0.k());
    }

    /* JADX INFO: renamed from: P0, reason: from getter */
    public final SlotReader getReader() {
        return this.reader;
    }

    public final void P1(Object value) {
        if (getInserting()) {
            this.writer.s1(value);
            return;
        }
        if (!this.reader.getHadNext()) {
            a4.b bVar = this.changeListWriter;
            SlotReader slotReader = this.reader;
            bVar.a(slotReader.a(slotReader.getParent()), value);
            return;
        }
        int iQ = this.reader.q() - 1;
        if (!this.changeListWriter.r()) {
            this.changeListWriter.e0(value, iQ);
            return;
        }
        a4.b bVar2 = this.changeListWriter;
        SlotReader slotReader2 = this.reader;
        bVar2.b0(value, slotReader2.a(slotReader2.getParent()), iQ);
    }

    @Override // kotlin.InterfaceC3901q
    public <T> T Q(AbstractC3853j0<T> key) {
        return (T) C3895p0.b(q0(), key);
    }

    @Override // kotlin.InterfaceC3901q
    public void R() {
        z0();
    }

    @Override // kotlin.InterfaceC3901q
    public void S(z30.a<l30.j0> effect) {
        this.changeListWriter.X(effect);
    }

    @Override // kotlin.InterfaceC3901q
    public AbstractC3818e0 U() {
        E1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF, C3804c0.l());
        if (getInserting()) {
            SlotWriter.z0(this.writer, 0, 1, null);
        }
        Object objA1 = a1();
        C3843h4 c3864k4 = objA1 instanceof C3843h4 ? (C3843h4) objA1 : null;
        if (c3864k4 == null) {
            c3864k4 = new C3864k4(new a(new b(getCompositeKeyHashCode(), this.forceRecomposeScopes, this.sourceMarkersEnabled, getComposition().getObserverHolder())), -1);
            P1(c3864k4);
        }
        InterfaceC3836g4 wrapped = c3864k4.getWrapped();
        s.g(wrapped, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl.CompositionContextHolder");
        a aVar = (a) wrapped;
        aVar.getRef().E(q0());
        z0();
        return aVar.getRef();
    }

    public void U0(List<l30.s<C3820e2, C3820e2>> references) {
        try {
            R0(references);
            l0();
        } catch (Throwable th2) {
            f0();
            throw th2;
        }
    }

    @Override // kotlin.InterfaceC3901q
    public void V() {
        z0();
    }

    @Override // kotlin.InterfaceC3901q
    public void W() {
        z0();
    }

    @Override // kotlin.InterfaceC3901q
    public boolean X(Object value) {
        if (s.e(a1(), value)) {
            return false;
        }
        P1(value);
        return true;
    }

    @Override // kotlin.InterfaceC3901q
    public void Y(int key) {
        if (this.pending != null) {
            C1(key, null, C3868l1.INSTANCE.a(), null);
            return;
        }
        S1();
        this.compositeKeyHashCode = Long.rotateLeft(Long.rotateLeft(getCompositeKeyHashCode(), 3) ^ ((long) key), 3) ^ ((long) this.rGroupIndex);
        this.rGroupIndex++;
        SlotReader slotReader = this.reader;
        if (getInserting()) {
            slotReader.c();
            this.writer.n1(key, InterfaceC3901q.INSTANCE.a());
            D0(false, null);
            return;
        }
        if (slotReader.n() == key && !slotReader.s()) {
            slotReader.W();
            D0(false, null);
            return;
        }
        if (!slotReader.I()) {
            int i11 = this.nodeIndex;
            int current = slotReader.getCurrent();
            l1();
            this.changeListWriter.S(i11, slotReader.T());
            C3789a0.F(this.invalidations, current, slotReader.getCurrent());
        }
        slotReader.c();
        this.inserting = true;
        this.providerCache = null;
        C0();
        SlotWriter slotWriter = this.writer;
        slotWriter.F();
        int currentGroup = slotWriter.getCurrentGroup();
        slotWriter.n1(key, InterfaceC3901q.INSTANCE.a());
        this.insertAnchor = slotWriter.B(currentGroup);
        D0(false, null);
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final boolean getIsComposing() {
        return this.isComposing;
    }

    @Override // kotlin.InterfaceC3901q
    public int a() {
        return getInserting() ? -this.writer.getParent() : this.reader.getParent();
    }

    public final Object a1() {
        if (getInserting()) {
            S1();
            return InterfaceC3901q.INSTANCE.a();
        }
        Object objL = this.reader.L();
        return (!this.reusing || (objL instanceof C3864k4)) ? objL : InterfaceC3901q.INSTANCE.a();
    }

    @Override // kotlin.InterfaceC3901q
    public boolean b(boolean value) {
        Object objA1 = a1();
        if ((objA1 instanceof Boolean) && value == ((Boolean) objA1).booleanValue()) {
            return false;
        }
        P1(Boolean.valueOf(value));
        return true;
    }

    public final Object b1() {
        if (getInserting()) {
            S1();
            return InterfaceC3901q.INSTANCE.a();
        }
        Object objL = this.reader.L();
        return (!this.reusing || (objL instanceof C3864k4)) ? objL instanceof C3843h4 ? ((C3843h4) objL).getWrapped() : objL : InterfaceC3901q.INSTANCE.a();
    }

    @Override // kotlin.InterfaceC3901q
    public boolean c(float value) {
        Object objA1 = a1();
        if ((objA1 instanceof Float) && value == ((Number) objA1).floatValue()) {
            return false;
        }
        P1(Float.valueOf(value));
        return true;
    }

    @Override // kotlin.InterfaceC3901q
    public boolean d(int value) {
        Object objA1 = a1();
        if ((objA1 instanceof Integer) && value == ((Number) objA1).intValue()) {
            return false;
        }
        P1(Integer.valueOf(value));
        return true;
    }

    @Override // kotlin.InterfaceC3901q
    public boolean e(long value) {
        Object objA1 = a1();
        if ((objA1 instanceof Long) && value == ((Number) objA1).longValue()) {
            return false;
        }
        P1(Long.valueOf(value));
        return true;
    }

    public final List<ComposeStackTraceFrame> e1() {
        InterfaceC3811d0 interfaceC3811d0I = this.parentContext.i();
        C3839h0 c3839h0 = interfaceC3811d0I instanceof C3839h0 ? (C3839h0) interfaceC3811d0I : null;
        if (c3839h0 == null) {
            return u.n();
        }
        Integer numE = n4.c.e(c3839h0.getSlotTable(), this.parentContext);
        if (numE == null) {
            return u.n();
        }
        SlotReader slotReaderX = c3839h0.getSlotTable().x();
        try {
            List<ComposeStackTraceFrame> listG = n4.c.g(slotReaderX, numE.intValue(), 0);
            slotReaderX.d();
            return u.P0(listG, c3839h0.getComposer().e1());
        } catch (Throwable th2) {
            slotReaderX.d();
            throw th2;
        }
    }

    @Override // kotlin.InterfaceC3901q
    public <V, T> void f(V value, p<? super T, ? super V, l30.j0> block) {
        if (getInserting()) {
            this.insertFixups.f(value, block);
        } else {
            this.changeListWriter.d0(value, block);
        }
    }

    public final void f1(z30.a<l30.j0> block) {
        if (this.isComposing) {
            C3804c0.c("Preparing a composition while composing is not supported");
        }
        this.isComposing = true;
        try {
            block.invoke();
        } finally {
            this.isComposing = false;
        }
    }

    @Override // kotlin.InterfaceC3901q
    public boolean g(double value) {
        Object objA1 = a1();
        if ((objA1 instanceof Double) && value == ((Number) objA1).doubleValue()) {
            return false;
        }
        P1(Double.valueOf(value));
        return true;
    }

    @Override // kotlin.InterfaceC3901q
    /* JADX INFO: renamed from: h, reason: from getter */
    public boolean getInserting() {
        return this.inserting;
    }

    public final boolean h1(t0<Object, Object> invalidationsRequested, InterfaceC3885n4 shouldPause) {
        if (!this.changes.c()) {
            C3804c0.c("Expected applyChanges() to have been called");
        }
        if (b4.g.f(invalidationsRequested) <= 0 && this.invalidations.isEmpty() && !this.forciblyRecompose) {
            return false;
        }
        this.shouldPauseCallback = shouldPause;
        try {
            v0(invalidationsRequested, null);
            this.shouldPauseCallback = null;
            return this.changes.d();
        } catch (Throwable th2) {
            this.shouldPauseCallback = null;
            throw th2;
        }
    }

    @Override // kotlin.InterfaceC3901q
    public void i(boolean changed) {
        if (!(this.groupNodeCount == 0)) {
            C3804c0.c("No nodes can be emitted before calling deactivateToEndGroup");
        }
        if (getInserting()) {
            return;
        }
        if (!changed) {
            y1();
            return;
        }
        int current = this.reader.getCurrent();
        int end = this.reader.getEnd();
        this.changeListWriter.d();
        C3789a0.F(this.invalidations, current, end);
        this.reader.U();
    }

    @Override // kotlin.InterfaceC3901q
    public InterfaceC3901q j(int key) {
        Y(key);
        j0();
        return this;
    }

    @Override // kotlin.InterfaceC3901q
    public boolean k() {
        C3898p3 c3898p3L0;
        return (getInserting() || this.reusing || this.providersInvalid || (c3898p3L0 = L0()) == null || c3898p3L0.n() || this.forciblyRecompose) ? false : true;
    }

    public final void k0() {
        this.providerUpdates = null;
    }

    @Override // kotlin.InterfaceC3901q
    public InterfaceC3810d<?> l() {
        return this.applier;
    }

    @Override // kotlin.InterfaceC3901q
    public InterfaceC3878m4 m() {
        C3796b c3796bA;
        C3898p3 c3898p3 = null;
        C3898p3 c3898p32 = C3921s5.f(this.invalidateStack) ? (C3898p3) C3921s5.i(this.invalidateStack) : null;
        if (c3898p32 != null) {
            c3898p32.I(false);
            l<InterfaceC3811d0, l30.j0> lVarG0 = G0(c3898p32);
            if (lVarG0 != null) {
                this.changeListWriter.f(lVarG0, getComposition());
            }
            if (c3898p32.q()) {
                c3898p32.L(false);
                this.changeListWriter.k(c3898p32);
                c3898p32.M(false);
                if (c3898p32.p()) {
                    c3898p32.K(false);
                    this.reusing = false;
                }
            }
        }
        if (c3898p32 != null && !c3898p32.s() && (c3898p32.t() || this.forceRecomposeScopes)) {
            if (c3898p32.getAnchor() == null) {
                if (getInserting()) {
                    SlotWriter slotWriter = this.writer;
                    c3796bA = slotWriter.B(slotWriter.getParent());
                } else {
                    SlotReader slotReader = this.reader;
                    c3796bA = slotReader.a(slotReader.getParent());
                }
                c3898p32.D(c3796bA);
            }
            c3898p32.F(false);
            c3898p3 = c3898p32;
        }
        y0(false);
        return c3898p3;
    }

    @Override // kotlin.InterfaceC3901q
    public void n() {
        C1(R.styleable.AppCompatTheme_windowMinWidthMinor, null, C3868l1.INSTANCE.b(), null);
        this.nodeExpected = true;
    }

    public final void n0(t0<Object, Object> invalidationsRequested, p<? super InterfaceC3901q, ? super Integer, l30.j0> content, InterfaceC3885n4 shouldPause) {
        if (!this.changes.c()) {
            C3804c0.c("Expected applyChanges() to have been called");
        }
        this.shouldPauseCallback = shouldPause;
        try {
            v0(invalidationsRequested, content);
        } finally {
            this.shouldPauseCallback = null;
        }
    }

    @Override // kotlin.InterfaceC3901q
    public void o(C3877m3<?>[] values) {
        InterfaceC3821e3 interfaceC3821e3N1;
        InterfaceC3821e3 interfaceC3821e3Q0 = q0();
        E1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_GEO_RULE_ENABLED, C3804c0.j());
        boolean z11 = true;
        boolean z12 = false;
        if (getInserting()) {
            interfaceC3821e3N1 = N1(interfaceC3821e3Q0, C3895p0.d(values, interfaceC3821e3Q0, null, 4, null));
            this.writerHasAProvider = true;
        } else {
            Object objB = this.reader.B(0);
            s.g(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC3821e3 interfaceC3821e3 = (InterfaceC3821e3) objB;
            Object objB2 = this.reader.B(1);
            s.g(objB2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC3821e3 interfaceC3821e32 = (InterfaceC3821e3) objB2;
            InterfaceC3821e3 interfaceC3821e3C = C3895p0.c(values, interfaceC3821e3Q0, interfaceC3821e32);
            if (k() && !this.reusing && s.e(interfaceC3821e32, interfaceC3821e3C)) {
                x1();
                interfaceC3821e3N1 = interfaceC3821e3;
            } else {
                interfaceC3821e3N1 = N1(interfaceC3821e3Q0, interfaceC3821e3C);
                if (!this.reusing && s.e(interfaceC3821e3N1, interfaceC3821e3)) {
                    z11 = false;
                }
                z12 = z11;
            }
        }
        if (z12 && !getInserting()) {
            n1(interfaceC3821e3N1);
        }
        this.providersInvalidStack.h(C3789a0.q(this.providersInvalid));
        this.providersInvalid = z12;
        this.providerCache = interfaceC3821e3N1;
        C1(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT, C3804c0.g(), C3868l1.INSTANCE.a(), interfaceC3821e3N1);
    }

    @Override // kotlin.InterfaceC3901q
    /* JADX INFO: renamed from: p, reason: from getter */
    public long getCompositeKeyHashCode() {
        return this.compositeKeyHashCode;
    }

    @Override // kotlin.InterfaceC3901q
    public boolean q(boolean parametersChanged, int flags) {
        C3898p3 c3898p3L0;
        if ((flags & 1) != 0 || (!getInserting() && !this.reusing)) {
            return parametersChanged || !k();
        }
        InterfaceC3885n4 interfaceC3885n4 = this.shouldPauseCallback;
        if (interfaceC3885n4 == null || (c3898p3L0 = L0()) == null || !interfaceC3885n4.a() || c3898p3L0.q()) {
            return true;
        }
        c3898p3L0.O(true);
        c3898p3L0.M(this.reusing);
        c3898p3L0.H(true);
        this.changeListWriter.Q(c3898p3L0);
        this.parentContext.u(c3898p3L0);
        return false;
    }

    @Override // kotlin.InterfaceC3901q
    public void r(int marker) {
        if (marker < 0) {
            int i11 = -marker;
            SlotWriter slotWriter = this.writer;
            while (true) {
                int parent = slotWriter.getParent();
                if (parent <= i11) {
                    return;
                } else {
                    y0(slotWriter.w0(parent));
                }
            }
        } else {
            if (getInserting()) {
                SlotWriter slotWriter2 = this.writer;
                while (getInserting()) {
                    y0(slotWriter2.w0(slotWriter2.getParent()));
                }
            }
            SlotReader slotReader = this.reader;
            while (true) {
                int parent2 = slotReader.getParent();
                if (parent2 <= marker) {
                    return;
                } else {
                    y0(slotReader.K(parent2));
                }
            }
        }
    }

    @Override // kotlin.InterfaceC3901q
    /* JADX INFO: renamed from: s, reason: from getter */
    public h getApplyCoroutineContext() {
        return this.applyCoroutineContext;
    }

    @Override // kotlin.InterfaceC3901q
    public InterfaceC3888o0 t() {
        return q0();
    }

    public final void t0() {
        C3921s5.a(this.invalidateStack);
        this.invalidations.clear();
        this.changes.a();
        this.providerUpdates = null;
    }

    @Override // kotlin.InterfaceC3901q
    public void u() {
        R1();
        if (getInserting()) {
            C3804c0.c("useNode() called while inserting");
        }
        Object objO0 = O0(this.reader);
        this.changeListWriter.x(objO0);
        if (this.reusing && (objO0 instanceof InterfaceC3880n)) {
            this.changeListWriter.f0(objO0);
        }
    }

    public final void u0() {
        a0 a0Var = a0.f34257a;
        Object objA = a0Var.a("Compose:Composer.dispose");
        try {
            this.parentContext.y(this);
            t0();
            l().clear();
            this.isDisposed = true;
            l30.j0 j0Var = l30.j0.f45804a;
            a0Var.b(objA);
        } catch (Throwable th2) {
            a0.f34257a.b(objA);
            throw th2;
        }
    }

    @Override // kotlin.InterfaceC3901q
    public void v(InterfaceC3884n3 scope) {
        C3898p3 c3898p3 = scope instanceof C3898p3 ? (C3898p3) scope : null;
        if (c3898p3 != null) {
            c3898p3.O(true);
        }
    }

    @Override // kotlin.InterfaceC3901q
    public void w(Object value) {
        J1(value);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void w1() {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C3950x.w1():void");
    }

    @Override // kotlin.InterfaceC3901q
    public void x() {
        z0();
        z0();
        this.providersInvalid = C3789a0.p(this.providersInvalidStack.g());
        this.providerCache = null;
    }

    @Override // kotlin.InterfaceC3901q
    public void y() {
        y0(true);
    }

    @Override // kotlin.InterfaceC3901q
    public void z() {
        z0();
        C3898p3 c3898p3L0 = L0();
        if (c3898p3L0 == null || !c3898p3L0.t()) {
            return;
        }
        c3898p3L0.E(true);
    }

    /* JADX INFO: renamed from: z3.x$a */
    /* JADX INFO: compiled from: ComposerImpl.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002R\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tR\u001b\u0010\u0004\u001a\u00060\u0002R\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lz3/x$a;", "Lz3/g4;", "Lz3/x$b;", "Lz3/x;", "ref", "<init>", "(Lz3/x$b;)V", "Ll30/j0;", "c", "()V", "d", "h", "a", "Lz3/x$b;", "()Lz3/x$b;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements InterfaceC3836g4 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final b ref;

        public a(b bVar) {
            this.ref = bVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getRef() {
            return this.ref;
        }

        @Override // kotlin.InterfaceC3836g4
        public void d() {
            this.ref.A();
        }

        @Override // kotlin.InterfaceC3836g4
        public void h() {
            this.ref.A();
        }

        @Override // kotlin.InterfaceC3836g4
        public void c() {
        }
    }
}

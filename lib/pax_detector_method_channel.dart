import 'package:flutter/foundation.dart';
import 'package:flutter/services.dart';

import 'pax_detector_platform_interface.dart';

/// An implementation of [PaxDetectorPlatform] that uses method channels.
class MethodChannelPaxDetector extends PaxDetectorPlatform {
  /// The method channel used to interact with the native platform.
  @visibleForTesting
  final methodChannel = const MethodChannel('pax_detector');

  @override
  Future<String?> getPlatformVersion() async {
    final version = await methodChannel.invokeMethod<String>(
      'getPlatformVersion',
    );
    return version;
  }

  @override
  Future<bool> isPaxSdkAvailable() async {
    final isPaxSdkAvailable = await methodChannel.invokeMethod<bool>(
      'isPaxSdkAvailable',
    );
    return isPaxSdkAvailable ?? false;
  }
}

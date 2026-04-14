import 'package:plugin_platform_interface/plugin_platform_interface.dart';

import 'pax_detector_method_channel.dart';

abstract class PaxDetectorPlatform extends PlatformInterface {
  /// Constructs a PaxDetectorPlatform.
  PaxDetectorPlatform() : super(token: _token);

  static final Object _token = Object();

  static PaxDetectorPlatform _instance = MethodChannelPaxDetector();

  /// The default instance of [PaxDetectorPlatform] to use.
  ///
  /// Defaults to [MethodChannelPaxDetector].
  static PaxDetectorPlatform get instance => _instance;

  /// Platform-specific implementations should set this with their own
  /// platform-specific class that extends [PaxDetectorPlatform] when
  /// they register themselves.
  static set instance(PaxDetectorPlatform instance) {
    PlatformInterface.verifyToken(instance, _token);
    _instance = instance;
  }

  Future<String?> getPlatformVersion() {
    throw UnimplementedError('platformVersion() has not been implemented.');
  }

  Future<bool> isPaxSdkAvailable() {
    throw UnimplementedError('isPaxSdkAvailable() has not been implemented.');
  }
}

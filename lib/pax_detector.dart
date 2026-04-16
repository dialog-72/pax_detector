import 'pax_detector_platform_interface.dart';

class PaxDetector {
  Future<bool> isPaxSdkAvailable() {
    return PaxDetectorPlatform.instance.isPaxSdkAvailable();
  }
}

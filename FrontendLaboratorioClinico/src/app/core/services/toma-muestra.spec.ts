import { TestBed } from '@angular/core/testing';

import { TomaMuestra } from './toma-muestra';

describe('TomaMuestra', () => {
  let service: TomaMuestra;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(TomaMuestra);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});

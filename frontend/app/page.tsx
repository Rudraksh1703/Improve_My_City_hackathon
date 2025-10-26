'use client';

import { useEffect } from 'react';
import ScrollExpandMedia from '@/components/ui/scroll-expansion-hero';
// Import your existing Complaint Form component here if it's separate

// --- Hero Content Configuration ---
const smartCityContent = {
  // Assuming 'image' based on the initial screenshot, update to 'video' if needed
  mediaType: 'image' as 'image' | 'video',
  // Placeholder media source for the expanding card (use your actual path)
  mediaSrc: '/images/smart_city_card_poster.jpg',
  // Background image (mountains/clouds)
  background: '/images/mountain_hero_bg.jpg',
  title: 'IMPROVE MY CITY',
  date: 'Smart City Consultant Management',
  scrollToExpand: 'Scroll to Expand Demo',
  // Target background color for the form section (#6353C4 is an inferred purple-600)
  formBgColor: '#6353C4',
};

// --- Form Section Component (Wraps your actual form) ---
const ComplaintFormSection = () => {
  // NOTE: The -mt-XX is crucial to pull the form up into the newly purple hero background
  return (
    <div className='flex justify-center -mt-20 sm:-mt-32 md:-mt-40'>
      <div className='w-full max-w-4xl p-8 sm:p-10 md:p-12 bg-white rounded-xl shadow-2xl'>

        <h2 className='text-2xl md:text-3xl font-bold mb-6 text-gray-800 text-center'>
          Submit Your Complaint
        </h2>

        {/*
          *****************************************************************
          *** CRITICAL: PASTE YOUR ENTIRE EXISTING COMPLAINT FORM CODE HERE ***
          *****************************************************************

          This ensures all fields, logic, and especially the backend connection
          for mail automation and database remain 100% unchanged.

          Replace the placeholder below with your complete form JSX:
        */}
        <div className="w-full">
            {/* If your form is a separate component, import it and use it here: */}
            {/* <ComplaintForm /> */}

            {/* If you are pasting the raw form JSX, include everything from the form tag down: */}
            <div className="bg-gray-50 p-6 rounded-lg">
              <p className='text-lg text-gray-600 mb-4'>
                📝 <strong>PASTE YOUR COMPLAINT FORM HERE</strong>
              </p>
              <p className='text-sm text-gray-500'>
                Replace this placeholder with your complete complaint form code including:
              </p>
              <ul className='text-sm text-gray-500 mt-2 space-y-1'>
                <li>• Form fields (name, email, phone, issue type, etc.)</li>
                <li>• Image upload functionality</li>
                <li>• Form validation</li>
                <li>• Submit handlers</li>
                <li>• All styling and layout</li>
              </ul>
            </div>
        </div>
      </div>
    </div>
  );
};


// --- Main Page Component ---
const SmartCityHeroPage = () => {
  useEffect(() => {
    // Ensures the page starts at the top for the animation
    window.scrollTo(0, 0);
  }, []);

  return (
    <div className='min-h-screen'>
      <ScrollExpandMedia
        mediaType={smartCityContent.mediaType}
        mediaSrc={smartCityContent.mediaSrc}
        bgImageSrc={smartCityContent.background}
        title={smartCityContent.title}
        date={smartCityContent.date}
        scrollToExpand={smartCityContent.scrollToExpand}
        formBgColor={smartCityContent.formBgColor}
      >
        {/* The ComplaintFormSection appears when the hero fully expands */}
        <ComplaintFormSection />
      </ScrollExpandMedia>
    </div>
  );
};

export default SmartCityHeroPage;

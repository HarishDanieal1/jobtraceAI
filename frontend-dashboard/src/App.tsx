import React, { useState, useEffect } from 'react';

// Define what a Job Application object looks like inside our TypeScript UI
interface JobApplication {
  id: string;
  companyName: string;
  jobTitle: string;
  status: 'Scraped' | 'Applied' | 'Interviewing' | 'Offer' | 'Rejected' | 'Ghosted';
}

const COLUMNS: Array<JobApplication['status']> = ['Scraped', 'Applied', 'Interviewing', 'Offer'];

export default function App() {
  const [jobs, setJobs] = useState<JobApplication[]>([]);
  const [loading, setLoading] = useState(true);

  // Simulation of loading our data from the backend engine
  useEffect(() => {
    // In production, this fetch will call: http://localhost:8080/api/v1/jobs
    const mockData: JobApplication[] = [
      { id: '1', companyName: 'Google', jobTitle: 'Software Engineer Intern', status: 'Scraped' },
      { id: '2', companyName: 'Microsoft', jobTitle: 'Full Stack Engineer', status: 'Applied' },
      { id: '3', companyName: 'Supabase', jobTitle: 'Backend Developer', status: 'Interviewing' }
    ];
    setJobs(mockData);
    setLoading(false);
  }, []);

  // Updates the visual card position when you select a new lane state
  const moveJobStatus = (id: string, newStatus: JobApplication['status']) => {
    setJobs(prevJobs => 
      prevJobs.map(job => job.id === id ? { ...job, status: newStatus } : job)
    );
    // Future expansion: Send an HTTP PATCH request to the backend engine here
    console.log(`Saved update to database: Job ${id} moved to ${newStatus}`);
  };

  if (loading) return <div style={{ padding: '20px', fontFamily: 'sans-serif' }}>Loading your dashboard layout...</div>;

  return (
    <div style={{ padding: '24px', fontFamily: 'Arial, sans-serif', backgroundColor: '#f9f9f9', minHeight: '100vh' }}>
      <header style={{ marginBottom: '32px' }}>
        <h1 style={{ color: '#111', margin: 0 }}>💼 JobTrace AI Workflow</h1>
        <p style={{ color: '#666', marginTop: '4px' }}>Organize your job hunt pipeline in real time.</p>
      </header>

      {/* The Kanban Board Layout Grid */}
      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(4, 1fr)', gap: '16px' }}>
        {COLUMNS.map(column => (
          <div key={column} style={{ backgroundColor: '#eaeaea', borderRadius: '8px', padding: '12px', minHeight: '400px' }}>
            <h3 style={{ textTransform: 'uppercase', fontSize: '14px', color: '#444', letterSpacing: '0.5px' }}>
              {column} ({jobs.filter(j => j.status === column).length})
            </h3>
            
            {/* Filter and display cards that belong to this specific lane */}
            <div style={{ marginTop: '12px', display: 'flex', flexDirection: 'column', gap: '8px' }}>
              {jobs.filter(job => job.status === column).map(job => (
                <div key={job.id} style={{ backgroundColor: '#fff', borderRadius: '6px', padding: '12px', boxShadow: '0 1px 3px rgba(0,0,0,0.1)', borderLeft: '4px solid #0070f3' }}>
                  <h4 style={{ margin: '0 0 4px 0', fontSize: '16px' }}>{job.companyName}</h4>
                  <p style={{ margin: '0 0 12px 0', fontSize: '14px', color: '#555' }}>{job.jobTitle}</p>
                  
                  {/* Practical drop-down menu selector to update states manually */}
                  <select 
                    value={job.status} 
                    onChange={(e) => moveJobStatus(job.id, e.target.value as JobApplication['status'])}
                    style={{ width: '100%', padding: '4px', borderRadius: '4px', border: '1px solid #ccc', fontSize: '12px' }}
                  >
                    <option value="Scraped">Scraped</option>
                    <option value="Applied">Applied</option>
                    <option value="Interviewing">Interviewing</option>
                    <option value="Offer">Offer</option>
                  </select>
                </div>
              ))}
            </div>
          </div>
        ))}
      </div>
    </div>
  );
}